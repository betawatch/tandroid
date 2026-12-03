// default package

import java.io.EOFException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class bn5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public bn5(no3 no3Var) {
        int d0;
        byte b;
        byte b2;
        v79 v79Var = (v79) no3Var.b;
        long j = v79Var.b;
        fj4 fj4Var = (fj4) no3Var.d;
        g61 g61Var = (g61) fj4Var.b;
        int i = ((dn5) no3Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = g61Var.read(bArr, i2, 3 - i2);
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
                int read2 = g61Var.read(bArr2, i3, 4 - i3);
                if (read2 <= 0) {
                    throw new EOFException();
                }
                i3 += read2;
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            d0 = ((fj4Var.a0() & 255) << 16) | ((fj4Var.a0() & 255) << 8) | (fj4Var.a0() & 255);
            this.c = d0;
        } else if (i == 3) {
            d0 = fj4Var.c0();
            this.c = d0;
        } else {
            d0 = fj4Var.d0();
            this.c = d0;
        }
        if (i > 2) {
            fj4Var.a0();
            byte a0 = fj4Var.a0();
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
            boolean z = (b4 & a0) != 0;
            this.e = z;
            this.d = (b3 & a0) != 0;
            boolean z2 = (b5 & a0) != 0;
            this.f = z2;
            if (i == 3) {
                if (z) {
                    this.g = fj4Var.c0();
                    d0 -= 4;
                    this.c = d0;
                }
                if (z2) {
                    fj4Var.a0();
                    d0--;
                    this.c = d0;
                }
                if ((a0 & b) != 0) {
                    fj4Var.a0();
                    this.c = d0 - 1;
                }
            } else {
                if ((b & a0) != 0) {
                    fj4Var.a0();
                    d0--;
                    this.c = d0;
                }
                if (z2) {
                    fj4Var.a0();
                    d0--;
                    this.c = d0;
                }
                if ((a0 & b2) != 0) {
                    this.g = fj4Var.d0();
                    this.c = d0 - 4;
                }
            }
        }
        this.b = (int) (v79Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", bn5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
