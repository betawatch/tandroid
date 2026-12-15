// default package

import java.io.EOFException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tp5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public tp5(lp3 lp3Var) {
        int N;
        byte b;
        byte b2;
        rb9 rb9Var = (rb9) lp3Var.b;
        long j = rb9Var.b;
        yl4 yl4Var = (yl4) lp3Var.d;
        u61 u61Var = (u61) yl4Var.b;
        int i = ((vp5) lp3Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = u61Var.read(bArr, i2, 3 - i2);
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
                int read2 = u61Var.read(bArr2, i3, 4 - i3);
                if (read2 <= 0) {
                    throw new EOFException();
                }
                i3 += read2;
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            N = ((yl4Var.G() & 255) << 16) | ((yl4Var.G() & 255) << 8) | (yl4Var.G() & 255);
            this.c = N;
        } else if (i == 3) {
            N = yl4Var.M();
            this.c = N;
        } else {
            N = yl4Var.N();
            this.c = N;
        }
        if (i > 2) {
            yl4Var.G();
            byte G = yl4Var.G();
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
            boolean z = (b4 & G) != 0;
            this.e = z;
            this.d = (b3 & G) != 0;
            boolean z2 = (b5 & G) != 0;
            this.f = z2;
            if (i == 3) {
                if (z) {
                    this.g = yl4Var.M();
                    N -= 4;
                    this.c = N;
                }
                if (z2) {
                    yl4Var.G();
                    N--;
                    this.c = N;
                }
                if ((G & b) != 0) {
                    yl4Var.G();
                    this.c = N - 1;
                }
            } else {
                if ((b & G) != 0) {
                    yl4Var.G();
                    N--;
                    this.c = N;
                }
                if (z2) {
                    yl4Var.G();
                    N--;
                    this.c = N;
                }
                if ((G & b2) != 0) {
                    this.g = yl4Var.N();
                    this.c = N - 4;
                }
            }
        }
        this.b = (int) (rb9Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", tp5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
