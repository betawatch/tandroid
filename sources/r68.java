// default package

import java.io.EOFException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r68 {
    public final s68 a = new s68();
    public final td8 b = new td8(0, new byte[65025]);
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
            s68 s68Var = this.a;
            if (i5 >= s68Var.c) {
                break;
            }
            int[] iArr = s68Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(og3 og3Var) {
        int i;
        v2h.q(og3Var != null);
        boolean z = this.e;
        td8 td8Var = this.b;
        if (z) {
            this.e = false;
            td8Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            s68 s68Var = this.a;
            if (i2 < 0) {
                if (s68Var.b(og3Var, -1L) && s68Var.a(og3Var, true)) {
                    int i3 = s68Var.d;
                    if ((s68Var.a & 1) == 1 && td8Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        og3Var.j(i3, false);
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
                td8Var.c(td8Var.c + a);
                try {
                    og3Var.d(td8Var.a, td8Var.c, a, false);
                    td8Var.M(td8Var.c + a);
                    this.e = s68Var.f[i4 + (-1)] != 255;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == s68Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
