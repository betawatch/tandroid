// default package

import java.io.EOFException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bl5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public bl5(wn3 wn3Var) {
        int M;
        byte b;
        byte b2;
        b59 b59Var = (b59) wn3Var.b;
        long j = b59Var.b;
        tk3 tk3Var = (tk3) wn3Var.d;
        i61 i61Var = (i61) tk3Var.b;
        int i = ((dl5) wn3Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = i61Var.read(bArr, i2, 3 - i2);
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
                int read2 = i61Var.read(bArr2, i3, 4 - i3);
                if (read2 <= 0) {
                    throw new EOFException();
                }
                i3 += read2;
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            M = ((tk3Var.H() & 255) << 16) | ((tk3Var.H() & 255) << 8) | (tk3Var.H() & 255);
            this.c = M;
        } else if (i == 3) {
            M = tk3Var.K();
            this.c = M;
        } else {
            M = tk3Var.M();
            this.c = M;
        }
        if (i > 2) {
            tk3Var.H();
            byte H = tk3Var.H();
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
            boolean z = (b4 & H) != 0;
            this.e = z;
            this.d = (b3 & H) != 0;
            boolean z2 = (b5 & H) != 0;
            this.f = z2;
            if (i == 3) {
                if (z) {
                    this.g = tk3Var.K();
                    M -= 4;
                    this.c = M;
                }
                if (z2) {
                    tk3Var.H();
                    M--;
                    this.c = M;
                }
                if ((H & b) != 0) {
                    tk3Var.H();
                    this.c = M - 1;
                }
            } else {
                if ((b & H) != 0) {
                    tk3Var.H();
                    M--;
                    this.c = M;
                }
                if (z2) {
                    tk3Var.H();
                    M--;
                    this.c = M;
                }
                if ((H & b2) != 0) {
                    this.g = tk3Var.M();
                    this.c = M - 4;
                }
            }
        }
        this.b = (int) (b59Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", bl5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
