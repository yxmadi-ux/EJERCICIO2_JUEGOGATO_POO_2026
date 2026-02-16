/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gato;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 *
 * @author Elia
 */
public class Gato extends JFrame implements ActionListener {

    JButton[] b = new JButton[9];
    boolean turno = true;   // true = triangulo, false = circulo
    
    Color lila = new Color(210,180,255);//color lila

    public Gato(){

        setTitle("Juego Gato");
        setSize(350,350);
        setLayout(new GridLayout(3,3,5,5));
        getContentPane().setBackground(lila);

        for(int i=0;i<9;i++){
            b[i]=new JButton("");
            b[i].setFont(new Font("Arial",Font.BOLD,40));
            b[i].addActionListener(this);
            add(b[i]);
        }

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        JButton btn=(JButton)e.getSource();

        if(btn.getText().equals("")){
            btn.setText(turno ? "▲" : "●");
             if(turno){
                btn.setText("▲");
                btn.setForeground(Color.RED);   // triangulo rojo
            }else{
                btn.setText("●");
                btn.setForeground(Color.BLUE);  // circulo azul
        }
            turno=!turno;
            revisar();
        }
    }

    void revisar(){

        int[][] w={
            {0,1,2},{3,4,5},{6,7,8},
            {0,3,6},{1,4,7},{2,5,8},
            {0,4,8},{2,4,6}
        };

        // ---- revisar ganador ----
        for(int[] a:w){
            if(!b[a[0]].getText().equals("") &&
               b[a[0]].getText().equals(b[a[1]].getText()) &&
               b[a[1]].getText().equals(b[a[2]].getText())){

                JOptionPane.showMessageDialog(this,"Ganó "+b[a[0]].getText());
                reiniciar();
                return;
            }
        }

        // ---- revisar empate ----
        boolean lleno=true;
        for(JButton x:b){
            if(x.getText().equals("")){
                lleno=false;
                break;
            }
        }

        if(lleno){
            JOptionPane.showMessageDialog(this,"Empate");
            reiniciar();
        }
    }

    void reiniciar(){
        for(JButton x:b) x.setText("");
        turno=true;
    }

    public static void main(String[] args){
        new Gato();
    }
}