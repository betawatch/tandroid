// default package

import java.io.EOFException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class op5 {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public op5(jp3 jp3Var) {
        int N;
        byte b;
        byte b2;
        lb9 lb9Var = (lb9) jp3Var.b;
        long j = lb9Var.b;
        vl4 vl4Var = (vl4) jp3Var.d;
        u61 u61Var = (u61) vl4Var.b;
        int i = ((qp5) jp3Var.c).a;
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
            N = ((vl4Var.G() & 255) << 16) | ((vl4Var.G() & 255) << 8) | (vl4Var.G() & 255);
            this.c = N;
        } else if (i == 3) {
            N = vl4Var.M();
            this.c = N;
        } else {
            N = vl4Var.N();
            this.c = N;
        }
        if (i > 2) {
            vl4Var.G();
            byte G = vl4Var.G();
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
                    this.g = vl4Var.M();
                    N -= 4;
                    this.c = N;
                }
                if (z2) {
                    vl4Var.G();
                    N--;
                    this.c = N;
                }
                if ((G & b) != 0) {
                    vl4Var.G();
                    this.c = N - 1;
                }
            } else {
                if ((b & G) != 0) {
                    vl4Var.G();
                    N--;
                    this.c = N;
                }
                if (z2) {
                    vl4Var.G();
                    N--;
                    this.c = N;
                }
                if ((G & b2) != 0) {
                    this.g = vl4Var.N();
                    this.c = N - 4;
                }
            }
        }
        this.b = (int) (lb9Var.b - j);
    }

    public final String toString() {
        return String.format("%s[id=%s, bodysize=%d]", op5.class.getSimpleName(), this.a, Integer.valueOf(this.c));
    }
}
