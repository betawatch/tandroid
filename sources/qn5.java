// default package

import java.io.EOFException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qn5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public qn5(uo3 uo3Var) {
        int W;
        byte b;
        byte b2;
        o99 o99Var = (o99) uo3Var.b;
        long j = o99Var.b;
        xu4 xu4Var = (xu4) uo3Var.d;
        m61 m61Var = (m61) xu4Var.b;
        int i = ((sn5) uo3Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = m61Var.read(bArr, i2, 3 - i2);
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
                int read2 = m61Var.read(bArr2, i3, 4 - i3);
                if (read2 <= 0) {
                    throw new EOFException();
                }
                i3 += read2;
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            W = ((xu4Var.T() & 255) << 16) | ((xu4Var.T() & 255) << 8) | (xu4Var.T() & 255);
            this.c = W;
        } else if (i == 3) {
            W = xu4Var.V();
            this.c = W;
        } else {
            W = xu4Var.W();
            this.c = W;
        }
        if (i > 2) {
            xu4Var.T();
            byte T = xu4Var.T();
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
            boolean z = (b4 & T) != 0;
            this.e = z;
            this.d = (b3 & T) != 0;
            boolean z2 = (b5 & T) != 0;
            this.f = z2;
            if (i == 3) {
                if (z) {
                    this.g = xu4Var.V();
                    W -= 4;
                    this.c = W;
                }
                if (z2) {
                    xu4Var.T();
                    W--;
                    this.c = W;
                }
                if ((T & b) != 0) {
                    xu4Var.T();
                    this.c = W - 1;
                }
            } else {
                if ((b & T) != 0) {
                    xu4Var.T();
                    W--;
                    this.c = W;
                }
                if (z2) {
                    xu4Var.T();
                    W--;
                    this.c = W;
                }
                if ((T & b2) != 0) {
                    this.g = xu4Var.W();
                    this.c = W - 4;
                }
            }
        }
        this.b = (int) (o99Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", qn5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
