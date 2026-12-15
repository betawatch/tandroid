// default package

import java.io.EOFException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class oz7 {
    public final pz7 a = new pz7();
    public final p68 b = new p68(0, new byte[65025]);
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
            pz7 pz7Var = this.a;
            if (i5 >= pz7Var.c) {
                break;
            }
            int[] iArr = pz7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(yd3 yd3Var) {
        int i;
        a7f.p(yd3Var != null);
        boolean z = this.e;
        p68 p68Var = this.b;
        if (z) {
            this.e = false;
            p68Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            pz7 pz7Var = this.a;
            if (i2 < 0) {
                if (pz7Var.b(yd3Var, -1L) && pz7Var.a(yd3Var, true)) {
                    int i3 = pz7Var.d;
                    if ((pz7Var.a & 1) == 1 && p68Var.c == 0) {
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
                p68Var.c(p68Var.c + a);
                try {
                    yd3Var.d(p68Var.a, p68Var.c, a, false);
                    p68Var.M(p68Var.c + a);
                    this.e = pz7Var.f[i4 + (-1)] != 255;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == pz7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
