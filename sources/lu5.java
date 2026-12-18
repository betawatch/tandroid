// default package

import java.io.EOFException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lu5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public lu5(re3 re3Var) {
        int I;
        byte b;
        byte b2;
        ni9 ni9Var = (ni9) re3Var.b;
        long j = ni9Var.b;
        kn4 kn4Var = (kn4) re3Var.d;
        l71 l71Var = (l71) kn4Var.a;
        int i = ((nu5) re3Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = l71Var.read(bArr, i2, 3 - i2);
                if (read <= 0) {
                    throw new EOFException();
                }
                i2 += read;
            }
            this.a = new String(bArr, "ISO-8859-1");
        } else {
            byte[] bArr2 = new byte[4];
            int i3 = 0;
            while (i3 < 4) {
                int read2 = l71Var.read(bArr2, i3, 4 - i3);
                if (read2 <= 0) {
                    throw new EOFException();
                }
                i3 += read2;
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            I = ((kn4Var.B() & 255) << 16) | ((kn4Var.B() & 255) << 8) | (kn4Var.B() & 255);
            this.c = I;
        } else if (i == 3) {
            I = kn4Var.F();
            this.c = I;
        } else {
            I = kn4Var.I();
            this.c = I;
        }
        if (i > 2) {
            kn4Var.B();
            byte B = kn4Var.B();
            byte b5 = 64;
            if (i == 3) {
                b4 = 128;
                b2 = 0;
                b = 32;
                b3 = 0;
            } else {
                b = 64;
                b2 = 1;
                b5 = 4;
            }
            boolean z = (b4 & B) != 0;
            this.e = z;
            this.d = (b3 & B) != 0;
            boolean z2 = (b5 & B) != 0;
            this.f = z2;
            if (i == 3) {
                if (z) {
                    this.g = kn4Var.F();
                    I -= 4;
                    this.c = I;
                }
                if (z2) {
                    kn4Var.B();
                    I--;
                    this.c = I;
                }
                if ((B & b) != 0) {
                    kn4Var.B();
                    this.c = I - 1;
                }
            } else {
                if ((b & B) != 0) {
                    kn4Var.B();
                    I--;
                    this.c = I;
                }
                if (z2) {
                    kn4Var.B();
                    I--;
                    this.c = I;
                }
                if ((B & b2) != 0) {
                    this.g = kn4Var.I();
                    this.c = I - 4;
                }
            }
        }
        this.b = (int) (ni9Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", lu5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
