// default package

import java.io.EOFException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sv5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public sv5(b73 b73Var) {
        int M;
        byte b;
        byte b2;
        hk9 hk9Var = (hk9) b73Var.b;
        long j = hk9Var.b;
        oo4 oo4Var = (oo4) b73Var.d;
        l81 l81Var = (l81) oo4Var.b;
        int i = ((uv5) b73Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = l81Var.read(bArr, i2, 3 - i2);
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
                int read2 = l81Var.read(bArr2, i3, 4 - i3);
                if (read2 <= 0) {
                    throw new EOFException();
                }
                i3 += read2;
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            M = ((oo4Var.H() & 255) << 16) | ((oo4Var.H() & 255) << 8) | (oo4Var.H() & 255);
            this.c = M;
        } else if (i == 3) {
            M = oo4Var.K();
            this.c = M;
        } else {
            M = oo4Var.M();
            this.c = M;
        }
        if (i > 2) {
            oo4Var.H();
            byte H = oo4Var.H();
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
                    this.g = oo4Var.K();
                    M -= 4;
                    this.c = M;
                }
                if (z2) {
                    oo4Var.H();
                    M--;
                    this.c = M;
                }
                if ((H & b) != 0) {
                    oo4Var.H();
                    this.c = M - 1;
                }
            } else {
                if ((b & H) != 0) {
                    oo4Var.H();
                    M--;
                    this.c = M;
                }
                if (z2) {
                    oo4Var.H();
                    M--;
                    this.c = M;
                }
                if ((H & b2) != 0) {
                    this.g = oo4Var.M();
                    this.c = M - 4;
                }
            }
        }
        this.b = (int) (hk9Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", sv5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
