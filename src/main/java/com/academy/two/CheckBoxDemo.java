package com.academy.two;
import javax.swing.*;

public class CheckBoxDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(CheckBoxDemo::createAndShowGUI);
    }

    public static void createAndShowGUI() {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setTitle("CheckBox Demonstration");
        JPanel buttonPanel = new CheckBoxPanel();
        frame.setContentPane(buttonPanel);
        frame.pack();
        frame.setVisible(true);

    }
}