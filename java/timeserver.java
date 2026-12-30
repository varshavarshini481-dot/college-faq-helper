import java.io.*;
import java.net.*;
import java.util.*;
class timeclient
{
public static void main(String args[])throws IOException
{
Socket s=new Socket("localhost",12650):
Scanner fromserver=new Scanner(s.getInputStream());
String dt=fromserver.nextLine();
System.out.println(dt);
s.close();
}}
