// default package

import java.io.EOFException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class uz7 {
    public final vz7 a = new vz7();
    public final v68 b = new v68(0, new byte[65025]);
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
            vz7 vz7Var = this.a;
            if (i5 >= vz7Var.c) {
                break;
            }
            int[] iArr = vz7Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(yd3 yd3Var) {
        int i;
        o7f.p(yd3Var != null);
        boolean z = this.e;
        v68 v68Var = this.b;
        if (z) {
            this.e = false;
            v68Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            vz7 vz7Var = this.a;
            if (i2 < 0) {
                if (vz7Var.b(yd3Var, -1L) && vz7Var.a(yd3Var, true)) {
                    int i3 = vz7Var.d;
                    if ((vz7Var.a & 1) == 1 && v68Var.c == 0) {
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
                v68Var.c(v68Var.c + a);
                try {
                    yd3Var.d(v68Var.a, v68Var.c, a, false);
                    v68Var.M(v68Var.c + a);
                    this.e = vz7Var.f[i4 + (-1)] != 255;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == vz7Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
