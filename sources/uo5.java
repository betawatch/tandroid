// default package

import java.io.EOFException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class uo5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public uo5(xo3 xo3Var) {
        int U;
        byte b;
        byte b2;
        ta9 ta9Var = (ta9) xo3Var.b;
        long j = ta9Var.b;
        so4 so4Var = (so4) xo3Var.d;
        r61 r61Var = (r61) so4Var.b;
        int i = ((wo5) xo3Var.c).a;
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
            U = ((so4Var.K() & 255) << 16) | ((so4Var.K() & 255) << 8) | (so4Var.K() & 255);
            this.c = U;
        } else if (i == 3) {
            U = so4Var.S();
            this.c = U;
        } else {
            U = so4Var.U();
            this.c = U;
        }
        if (i > 2) {
            so4Var.K();
            byte K = so4Var.K();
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
            boolean z = (b4 & K) != 0;
            this.e = z;
            this.d = (b3 & K) != 0;
            boolean z2 = (b5 & K) != 0;
            this.f = z2;
            if (i == 3) {
                if (z) {
                    this.g = so4Var.S();
                    U -= 4;
                    this.c = U;
                }
                if (z2) {
                    so4Var.K();
                    U--;
                    this.c = U;
                }
                if ((K & b) != 0) {
                    so4Var.K();
                    this.c = U - 1;
                }
            } else {
                if ((b & K) != 0) {
                    so4Var.K();
                    U--;
                    this.c = U;
                }
                if (z2) {
                    so4Var.K();
                    U--;
                    this.c = U;
                }
                if ((K & b2) != 0) {
                    this.g = so4Var.U();
                    this.c = U - 4;
                }
            }
        }
        this.b = (int) (ta9Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", uo5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
