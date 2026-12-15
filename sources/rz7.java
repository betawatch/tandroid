// default package

import java.io.EOFException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rz7 {
    public final sz7 a = new sz7();
    public final s68 b = new s68(0, new byte[65025]);
    public int c = -1;
    public int d;
    public boolean e;

    public final int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            sz7 sz7Var = this.a;
            if (i5 >= sz7Var.c) {
                break;
            }
            int[] iArr = sz7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(yd3 yd3Var) {
        int i;
        k7f.p(yd3Var != null);
        boolean z = this.e;
        s68 s68Var = this.b;
        if (z) {
            this.e = false;
            s68Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            sz7 sz7Var = this.a;
            if (i2 < 0) {
                if (sz7Var.b(yd3Var, -1L) && sz7Var.a(yd3Var, true)) {
                    int i3 = sz7Var.d;
                    if ((sz7Var.a & 1) == 1 && s68Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        yd3Var.l(i3, false);
                        this.c = i;
                        i2 = i;
                    } catch (EOFException unused) {
                        return false;
                    }
                }
                return false;
            }
            int a = a(i2);
            int i4 = this.c + this.d;
            if (a > 0) {
                s68Var.c(s68Var.c + a);
                try {
                    yd3Var.d(s68Var.a, s68Var.c, a, false);
                    s68Var.M(s68Var.c + a);
                    this.e = sz7Var.f[i4 + (-1)] != 255;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == sz7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
