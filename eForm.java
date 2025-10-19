import java.awt.*;
import java.awt.event.*;

public class eForm extends Frame implements ActionListener {
    Button submitButton, exit;
    Label userLabel, employeeLabel, departmentLabel;
    TextField user_name, employee_ID, department;
    TextArea outputLabel;
    
    eForm() {
        //Frame
        setTitle("Employee Information Form");
        setSize(400, 400);
        setVisible(true);
        setLayout(new GridLayout(6,2,10,10));
        setBackground(Color.lightGray);


        userLabel = new Label("Enter Username: ");
        user_name = new TextField(10);

        employeeLabel = new Label("Enter employeeID: ");
        employee_ID = new TextField(10);

        departmentLabel = new Label("Enter Department: ");
        department = new TextField(10);


        submitButton = new Button("Submit");
        submitButton.addActionListener(this);

        exit = new Button("Exit");

        add(userLabel);
        add(user_name);

        add(employeeLabel);
        add(employee_ID);

        add(departmentLabel);
        add(department);

        add(submitButton);
        add(exit);

        add(new Label("Output: "));
        outputLabel = new TextArea("",5, 40, TextArea.SCROLLBARS_NONE);
        outputLabel.setEditable(false);
        add(outputLabel);

        exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("Exiting...");
                System.exit(0);
            }
        });

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String username = user_name.getText();
        String ID = employee_ID.getText();
        String dept = department.getText();

        outputLabel.setText("Username: " + username + "\n" +
                            "ID: " + ID + "\n" +
                            "Department: " + dept);
    }

    public static void main(String[] args) {
        new eForm();
    }


}

