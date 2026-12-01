/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package joptionpaneprac;

import javax.swing.JOptionPane;
/**
 *
 * @author yolan
 */
public class JOptionPanePrac {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        // Define the choices
        String[] options = {"Option 1", "Option 2", "Option 3"};

        // Build a string to display the options
        StringBuilder optionsMessage = new StringBuilder("Choose an option:\n");
        for (int i = 0; i < options.length; i++) {
            optionsMessage.append(i + 1).append(". ").append(options[i]).append("\n");
        }

        // Prompt the user to input a choice
        String userInput = JOptionPane.showInputDialog(null, optionsMessage.toString(), "Input Choice", JOptionPane.QUESTION_MESSAGE);

        // Process the user's input
        if (userInput != null && !userInput.isEmpty()) {
            try {
                int choice = Integer.parseInt(userInput);
                if (choice >= 1 && choice <= options.length) {
                    // Execute functionality based on the user's choice
                    switch (choice) {
                        case 1:
                            // Code for Option 1
                            JOptionPane.showMessageDialog(null, "You chose Option 1", "Option 1", JOptionPane.INFORMATION_MESSAGE);
                            break;
                        case 2:
                            // Code for Option 2
                            JOptionPane.showMessageDialog(null, "You chose Option 2", "Option 2", JOptionPane.INFORMATION_MESSAGE);
                            break;
                        case 3:
                            // Code for Option 3
                            JOptionPane.showMessageDialog(null, "You chose Option 3", "Option 3", JOptionPane.INFORMATION_MESSAGE);
                            break;
                        default:
                            // This should never happen because of the range check above
                            JOptionPane.showMessageDialog(null, "Invalid choice", "Error", JOptionPane.ERROR_MESSAGE);
                            break;
                    }
                } else {
                    // Handle out of range input
                    JOptionPane.showMessageDialog(null, "Invalid choice. Please choose a number between 1 and " + options.length, "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                // Handle non-integer input
                JOptionPane.showMessageDialog(null, "Invalid input. Please enter a valid integer.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            // Handle the case when the input is empty or cancelled
            JOptionPane.showMessageDialog(null, "No input provided", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
    }
    

