import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ATMSimulation extends JFrame {
    private JPasswordField pinField;
    private JButton loginButton;
    private JLabel statusLabel;

    private final String correctPIN = "1234";
    private double balance = 1000.0;

    public ATMSimulation() {
        setTitle("ATM Simulation");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel pinLabel = new JLabel("Enter PIN:");
        pinField = new JPasswordField(10);
        loginButton = new JButton("Login");
        statusLabel = new JLabel("");

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(pinLabel);
        panel.add(pinField);
        panel.add(new JLabel(""));
        panel.add(loginButton);
        panel.add(statusLabel);

        add(panel);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authenticate();
            }
        });
    }

    private void authenticate() {
        String pin = new String(pinField.getPassword());
        if (pin.equals(correctPIN)) {
            showATMOptions();
        } else {
            statusLabel.setText("Invalid PIN. Try again.");
        }
    }

    private void showATMOptions() {
        JFrame atmFrame = new JFrame("ATM Menu");
        atmFrame.setSize(400, 200);
        atmFrame.setLocationRelativeTo(this);

        JButton balanceBtn = new JButton("Check Balance");
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");

        JPanel panel = new JPanel();
        panel.add(balanceBtn);
        panel.add(depositBtn);
        panel.add(withdrawBtn);

        atmFrame.add(panel);

        balanceBtn.addActionListener(e -> 
            JOptionPane.showMessageDialog(atmFrame, "Balance: $" + balance));

        depositBtn.addActionListener(e -> {
            String amountStr = JOptionPane.showInputDialog("Enter deposit amount:");
            if (amountStr != null) {
                double amount = Double.parseDouble(amountStr);
                balance += amount;
                JOptionPane.showMessageDialog(atmFrame, "Deposited $" + amount);
            }
        });

        withdrawBtn.addActionListener(e -> {
            String amountStr = JOptionPane.showInputDialog("Enter withdraw amount:");
            if (amountStr != null) {
                double amount = Double.parseDouble(amountStr);
                if (amount <= balance) {
                    balance -= amount;
                    JOptionPane.showMessageDialog(atmFrame, "Withdrew $" + amount);
                } else {
                    JOptionPane.showMessageDialog(atmFrame, "Insufficient balance!");
                }
            }
        });

        atmFrame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ATMSimulation().setVisible(true));
    }
}