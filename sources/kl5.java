// default package

import java.io.EOFException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kl5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public kl5(cn3 cn3Var) {
        int M;
        byte b;
        byte b2;
        a69 a69Var = (a69) cn3Var.b;
        long j = a69Var.b;
        yj3 yj3Var = (yj3) cn3Var.d;
        j51 j51Var = (j51) yj3Var.b;
        int i = ((ml5) cn3Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = j51Var.read(bArr, i2, 3 - i2);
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
                int read2 = j51Var.read(bArr2, i3, 4 - i3);
                if (read2 <= 0) {
                    throw new EOFException();
                }
                i3 += read2;
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            M = ((yj3Var.H() & 255) << 16) | ((yj3Var.H() & 255) << 8) | (yj3Var.H() & 255);
            this.c = M;
        } else if (i == 3) {
            M = yj3Var.K();
            this.c = M;
        } else {
            M = yj3Var.M();
            this.c = M;
        }
        if (i > 2) {
            yj3Var.H();
            byte H = yj3Var.H();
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
                    this.g = yj3Var.K();
                    M -= 4;
                    this.c = M;
                }
                if (z2) {
                    yj3Var.H();
                    M--;
                    this.c = M;
                }
                if ((H & b) != 0) {
                    yj3Var.H();
                    this.c = M - 1;
                }
            } else {
                if ((b & H) != 0) {
                    yj3Var.H();
                    M--;
                    this.c = M;
                }
                if (z2) {
                    yj3Var.H();
                    M--;
                    this.c = M;
                }
                if ((H & b2) != 0) {
                    this.g = yj3Var.M();
                    this.c = M - 4;
                }
            }
        }
        this.b = (int) (a69Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", kl5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
