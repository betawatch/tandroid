// default package

import java.io.EOFException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qm5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public qm5(oh2 oh2Var) {
        int y;
        byte b;
        byte b2;
        m79 m79Var = (m79) oh2Var.b;
        long j = m79Var.b;
        bn3 bn3Var = (bn3) oh2Var.d;
        q61 q61Var = (q61) bn3Var.b;
        int i = ((sm5) oh2Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = q61Var.read(bArr, i2, 3 - i2);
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
                int read2 = q61Var.read(bArr2, i3, 4 - i3);
                if (read2 <= 0) {
                    throw new EOFException();
                }
                i3 += read2;
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            y = ((bn3Var.u() & 255) << 16) | ((bn3Var.u() & 255) << 8) | (bn3Var.u() & 255);
            this.c = y;
        } else if (i == 3) {
            y = bn3Var.w();
            this.c = y;
        } else {
            y = bn3Var.y();
            this.c = y;
        }
        if (i > 2) {
            bn3Var.u();
            byte u = bn3Var.u();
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
            boolean z = (b4 & u) != 0;
            this.e = z;
            this.d = (b3 & u) != 0;
            boolean z2 = (b5 & u) != 0;
            this.f = z2;
            if (i == 3) {
                if (z) {
                    this.g = bn3Var.w();
                    y -= 4;
                    this.c = y;
                }
                if (z2) {
                    bn3Var.u();
                    y--;
                    this.c = y;
                }
                if ((u & b) != 0) {
                    bn3Var.u();
                    this.c = y - 1;
                }
            } else {
                if ((b & u) != 0) {
                    bn3Var.u();
                    y--;
                    this.c = y;
                }
                if (z2) {
                    bn3Var.u();
                    y--;
                    this.c = y;
                }
                if ((u & b2) != 0) {
                    this.g = bn3Var.y();
                    this.c = y - 4;
                }
            }
        }
        this.b = (int) (m79Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", qm5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
