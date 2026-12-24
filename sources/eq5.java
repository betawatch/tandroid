// default package

import java.io.EOFException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class eq5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public eq5(ue3 ue3Var) {
        int V;
        byte b;
        byte b2;
        nd9 nd9Var = (nd9) ue3Var.b;
        long j = nd9Var.b;
        gm3 gm3Var = (gm3) ue3Var.d;
        r61 r61Var = (r61) gm3Var.b;
        int i = ((gq5) ue3Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = r61Var.read(bArr, i2, 3 - i2);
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
                int read2 = r61Var.read(bArr2, i3, 4 - i3);
                if (read2 <= 0) {
                    throw new EOFException();
                }
                i3 += read2;
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            V = ((gm3Var.S() & 255) << 16) | ((gm3Var.S() & 255) << 8) | (gm3Var.S() & 255);
            this.c = V;
        } else if (i == 3) {
            V = gm3Var.T();
            this.c = V;
        } else {
            V = gm3Var.V();
            this.c = V;
        }
        if (i > 2) {
            gm3Var.S();
            byte S = gm3Var.S();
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
            boolean z = (b4 & S) != 0;
            this.e = z;
            this.d = (b3 & S) != 0;
            boolean z2 = (b5 & S) != 0;
            this.f = z2;
            if (i == 3) {
                if (z) {
                    this.g = gm3Var.T();
                    V -= 4;
                    this.c = V;
                }
                if (z2) {
                    gm3Var.S();
                    V--;
                    this.c = V;
                }
                if ((S & b) != 0) {
                    gm3Var.S();
                    this.c = V - 1;
                }
            } else {
                if ((b & S) != 0) {
                    gm3Var.S();
                    V--;
                    this.c = V;
                }
                if (z2) {
                    gm3Var.S();
                    V--;
                    this.c = V;
                }
                if ((S & b2) != 0) {
                    this.g = gm3Var.V();
                    this.c = V - 4;
                }
            }
        }
        this.b = (int) (nd9Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", eq5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
