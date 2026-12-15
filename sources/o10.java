// default package

import android.graphics.Bitmap;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class o10 {
    public String a;
    public long b;
    public String c;
    public String d;
    public String e;
    public String f;
    public short g;
    public String h;
    public String i;
    public short j;
    public short k;
    public String l;
    public String m;
    public String n;
    public Bitmap o;
    public Bitmap p;
    public File q;

    public static o10 a(File file) {
        byte b;
        try {
            byte[] bArr = new byte[12];
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            randomAccessFile.readFully(bArr, 0, 8);
            randomAccessFile.close();
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            if (bArr[4] == 102 && bArr[5] == 116 && bArr[6] == 121 && bArr[7] == 112) {
                return new ip6(bufferedInputStream);
            }
            if (bArr[0] == 102 && bArr[1] == 76 && bArr[2] == 97 && bArr[3] == 99) {
                y28 y28Var = new y28(file);
                if (y28Var.s) {
                    return null;
                }
                return y28Var;
            }
            if (file.getAbsolutePath().endsWith("mp3") || (((b = bArr[0]) == 73 && bArr[1] == 68 && bArr[2] == 51) || (b == 84 && bArr[1] == 65 && bArr[2] == 71))) {
                return new rp6(bufferedInputStream, file.length());
            }
            y28 y28Var2 = new y28(file);
            if (y28Var2.s) {
                return null;
            }
            return y28Var2;
        } catch (Exception unused) {
            return null;
        }
    }
}
