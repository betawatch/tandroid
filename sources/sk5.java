// default package

import java.io.EOFException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sk5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public sk5(qg2 qg2Var) {
        int l0;
        byte b;
        byte b2;
        y39 y39Var = (y39) qg2Var.b;
        long j = y39Var.b;
        kg4 kg4Var = (kg4) qg2Var.d;
        k61 k61Var = (k61) kg4Var.a;
        int i = ((uk5) qg2Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = k61Var.read(bArr, i2, 3 - i2);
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
                int read2 = k61Var.read(bArr2, i3, 4 - i3);
                if (read2 <= 0) {
                    throw new EOFException();
                }
                i3 += read2;
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            l0 = ((kg4Var.j0() & 255) << 16) | ((kg4Var.j0() & 255) << 8) | (kg4Var.j0() & 255);
            this.c = l0;
        } else if (i == 3) {
            l0 = kg4Var.k0();
            this.c = l0;
        } else {
            l0 = kg4Var.l0();
            this.c = l0;
        }
        if (i > 2) {
            kg4Var.j0();
            byte j0 = kg4Var.j0();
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
            boolean z = (b4 & j0) != 0;
            this.e = z;
            this.d = (b3 & j0) != 0;
            boolean z2 = (b5 & j0) != 0;
            this.f = z2;
            if (i == 3) {
                if (z) {
                    this.g = kg4Var.k0();
                    l0 -= 4;
                    this.c = l0;
                }
                if (z2) {
                    kg4Var.j0();
                    l0--;
                    this.c = l0;
                }
                if ((j0 & b) != 0) {
                    kg4Var.j0();
                    this.c = l0 - 1;
                }
            } else {
                if ((b & j0) != 0) {
                    kg4Var.j0();
                    l0--;
                    this.c = l0;
                }
                if (z2) {
                    kg4Var.j0();
                    l0--;
                    this.c = l0;
                }
                if ((j0 & b2) != 0) {
                    this.g = kg4Var.l0();
                    this.c = l0 - 4;
                }
            }
        }
        this.b = (int) (y39Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", sk5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
