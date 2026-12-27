// default package

import java.io.EOFException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hv5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public hv5(s63 s63Var) {
        int V;
        byte b;
        byte b2;
        cj9 cj9Var = (cj9) s63Var.b;
        long j = cj9Var.b;
        gk3 gk3Var = (gk3) s63Var.d;
        e81 e81Var = (e81) gk3Var.b;
        int i = ((jv5) s63Var.c).a;
        byte b3 = 2;
        if (i == 2) {
            byte[] bArr = new byte[3];
            int i2 = 0;
            while (i2 < 3) {
                int read = e81Var.read(bArr, i2, 3 - i2);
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
                int read2 = e81Var.read(bArr2, i3, 4 - i3);
                if (read2 <= 0) {
                    throw new EOFException();
                }
                i3 += read2;
            }
            this.a = new String(bArr2, "ISO-8859-1");
        }
        byte b4 = 8;
        if (i == 2) {
            V = ((gk3Var.R() & 255) << 16) | ((gk3Var.R() & 255) << 8) | (gk3Var.R() & 255);
            this.c = V;
        } else if (i == 3) {
            V = gk3Var.U();
            this.c = V;
        } else {
            V = gk3Var.V();
            this.c = V;
        }
        if (i > 2) {
            gk3Var.R();
            byte R = gk3Var.R();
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
            boolean z = (b4 & R) != 0;
            this.e = z;
            this.d = (b3 & R) != 0;
            boolean z2 = (b5 & R) != 0;
            this.f = z2;
            if (i == 3) {
                if (z) {
                    this.g = gk3Var.U();
                    V -= 4;
                    this.c = V;
                }
                if (z2) {
                    gk3Var.R();
                    V--;
                    this.c = V;
                }
                if ((R & b) != 0) {
                    gk3Var.R();
                    this.c = V - 1;
                }
            } else {
                if ((b & R) != 0) {
                    gk3Var.R();
                    V--;
                    this.c = V;
                }
                if (z2) {
                    gk3Var.R();
                    V--;
                    this.c = V;
                }
                if ((R & b2) != 0) {
                    this.g = gk3Var.V();
                    this.c = V - 4;
                }
            }
        }
        this.b = (int) (cj9Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", hv5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
