import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.BasicStroke;
import java.awt.Stroke;
import java.awt.geom.AffineTransform; 
import java.awt.geom.GeneralPath;
import java.awt.Font;
   



public class SlytherinArmasi extends JPanel {

   @Override
   protected void paintComponent(Graphics g){
      super.paintComponent(g); // Arka planın temizlenmesi ve doğru çizim için mutlaka çağrılmalı.
      
   
      Graphics2D g2d = (Graphics2D) g;
      g2d.setRenderingHint(
          RenderingHints.KEY_ANTIALIASING,
          RenderingHints.VALUE_ANTIALIAS_ON
         );
         
      int merkezX = getWidth() / 2;
      g2d.setColor(Color.LIGHT_GRAY);
      g2d.setColor(new Color(0, 255, 0));
      
        
      int kaskGenislik = 120;
      int kaskYukseklik = 80;
      g2d.setColor(Color.DARK_GRAY);
      g2d.fillArc(merkezX - (kaskGenislik / 2), 80, kaskGenislik, kaskYukseklik, 0, 180);
        
         
    
   
   
   //Adım 1 Kılıç Çiziyorum
      AffineTransform eskiAci = g2d.getTransform();
      g2d.rotate(Math.toRadians(40), merkezX, 260);
    // Kılıcın namlusu
      g2d.setColor(new Color(189, 195, 199));
      g2d.fillRect(merkezX - 8, 70, 16, 360);
    
    // Kılıcın ucu
      GeneralPath kilicUcu = new GeneralPath();
      kilicUcu.moveTo(merkezX - 8, 430);
      kilicUcu.lineTo(merkezX + 8, 430);
      kilicUcu.lineTo(merkezX, 460);
      kilicUcu.closePath();
      g2d.fill(kilicUcu);
     
     // Kılıc Kabzası ve El koruması (Üstte)
      g2d.setColor(new Color(0, 255, 0)); // yesil
      g2d.fillRect(merkezX - 30, 110, 60, 10); // yatay el koruması (balçak)
      g2d.fillRect(merkezX - 6, 65, 12, 45);  // Tutamaç
      g2d.fillOval(merkezX - 10, 52, 20, 20);  // Kabza topuzu
      g2d.setTransform(eskiAci); // Tuvali tekrar düz hale getir (Çok önemli!)
         
         // Adım 2 Kalkan Çiziyorum
      GeneralPath kalkan = new GeneralPath();
      kalkan.moveTo(merkezX - 95, 160); // Üst sol
      kalkan.quadTo(merkezX, 140, merkezX + 95, 160); // Üst kavis
      kalkan.quadTo(merkezX + 95, 290, merkezX, 390); // Sağ kenardan alt sivri uca
      kalkan.quadTo(merkezX - 95, 290, merkezX - 95, 160); // Sol kenardan yukarı
      kalkan.closePath();
      g2d.setColor(new Color(0, 0, 40));
      AffineTransform eskiGolge = g2d.getTransform();
      g2d.translate(merkezX, 265);
      g2d.scale(1.10, 1.10);
      g2d.translate(-merkezX, -265);
      g2d.fill(kalkan);
      g2d.setTransform(eskiGolge);
   
   
         // Kalkan İç Rengi (Slytherin Koyu Yeşili)
      g2d.setColor(new Color(20, 90, 50));
      g2d.fill(kalkan);
   
         // Kalkan Kenarlığı (Gümüş Çerçeve)
      g2d.setColor(new Color(189, 195, 199));
      g2d.setStroke(new BasicStroke(5));
      g2d.draw(kalkan);
         
         // --- 3. ADIM: KILICA SARILAN YILAN ---
      Stroke eskiFirca = g2d.getStroke();
   
         // Yılanın gövde kalınlığı (22 piksel, uçları yuvarlak)
      g2d.setStroke(new BasicStroke(22, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
      g2d.setColor(new Color(46, 204, 113)); // Zümrüt yeşili yılan
         
         // 3A. Yılanın Ön Kıvrımları (Kalkanın ve kılıcın üstünden S çizerek geçer)
      GeneralPath yilanGovde = new GeneralPath();
      yilanGovde.moveTo(merkezX - 30, 350); // Kuyruk başlangıcı (altta)
         // Alt S kıvrımı
      yilanGovde.curveTo(merkezX + 70, 330, merkezX - 70, 270, merkezX + 40, 240);
         // Üst S kıvrımı (boynu)
      yilanGovde.curveTo(merkezX + 90, 210, merkezX - 60, 190, merkezX - 10, 175);
      g2d.draw(yilanGovde);
         
         // Yılanın Sırt Deseni (İnce koyu yeşil çizgi ile derinlik katma)
      g2d.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
      g2d.setColor(new Color(11, 83, 69));
      g2d.draw(yilanGovde);
         
         // 3B. Yılanın Kafası (Elmas/Üçgen formunda)
      GeneralPath yilanKafa = new GeneralPath();
      yilanKafa.moveTo(merkezX - 25, 175); // Boyun bağlantısı
      yilanKafa.lineTo(merkezX - 5, 155);  // Üst çene
      yilanKafa.lineTo(merkezX + 25, 175); // Burun ucu
      yilanKafa.lineTo(merkezX - 5, 190);  // Alt çene
      yilanKafa.closePath();
         
      g2d.setColor(new Color(46, 204, 113));
      g2d.fill(yilanKafa);
         
         // Yılanın Gözü ve Çatallı Dili
      g2d.setColor(Color.YELLOW);
      g2d.fillOval(merkezX + 2, 168, 6, 6); // Sarı göz
         
      g2d.setColor(Color.RED);
      g2d.setStroke(new BasicStroke(2));
      g2d.drawLine(merkezX + 25, 175, merkezX + 40, 170); // Üst dil ucu
      g2d.drawLine(merkezX + 25, 175, merkezX + 40, 180); // Alt dil ucu
         
      g2d.setStroke(eskiFirca); // Fırçayı eski haline döndür
         
         // --- 4. ADIM: ŞÖVALYE KASKI (En üst katman) ---
         // Miğfer Kubbesi
      GeneralPath kask = new GeneralPath();
      kask.moveTo(merkezX - 45, 150);
      kask.curveTo(merkezX - 45, 80, merkezX + 45, 80, merkezX + 45, 150); // Kubbe kavisi
      kask.lineTo(merkezX, 165); // Alt orta sivri burun koruması
      kask.closePath();
         
      g2d.setColor(new Color(127, 140, 141)); // Çelik grisi
      g2d.fill(kask);
      g2d.setColor(Color.DARK_GRAY);
      g2d.setStroke(new BasicStroke(3));
      g2d.draw(kask);
         
         // Göz Vizörü (Karanlık yarık)
      g2d.setColor(Color.BLACK);
      g2d.fillRect(merkezX - 32, 122, 64, 8);
      g2d.fillRect(merkezX - 4, 122, 8, 28); // Dikey nefes yarığı
      
      // Yazı tipi, boyutu ve rengi
      g2d.setFont(new Font("Serif", Font.BOLD, 24));
      g2d.setColor(new Color(20, 90, 50)); // Slytherin yeşili (veya Color.BLACK)
   
      String yazi = "S.Slytherin";
         
         // Yazının ekranda kaplayacağı piksel genişliğini ölç
      int yaziGenislik = g2d.getFontMetrics().stringWidth(yazi);
   
         // Merkez eksenine göre tam ortalı X ve alt kısımda Y koordinatı
      int yaziX = merkezX - (yaziGenislik / 2);
      int yaziY = 430;
       
         
      g2d.drawString(yazi, yaziX, yaziY);
   
   
   
      
      //Çizim kodları g2d.fillOval(50, 50, 150, 150); üstünde
   
   }
   public static void main (String[] args) {
      SwingUtilities.invokeLater(
         () -> {
            JFrame frame = new JFrame("Slytherin Çizimi");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 650);
            frame.add(new CizimPaneli());
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
         });
   }

}

