// default package

import java.io.EOFException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class e68 {
    public final f68 a = new f68();
    public final jd8 b = new jd8(0, new byte[65025]);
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
            f68 f68Var = this.a;
            if (i5 >= f68Var.c) {
                break;
            }
            int[] iArr = f68Var.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(tf3 tf3Var) {
        int i;
        nif.q(tf3Var != null);
        boolean z = this.e;
        jd8 jd8Var = this.b;
        if (z) {
            this.e = false;
            jd8Var.K(0);
        }
        while (!this.e) {
            int i2 = this.c;
            f68 f68Var = this.a;
            if (i2 < 0) {
                if (f68Var.b(tf3Var, -1L) && f68Var.a(tf3Var, true)) {
                    int i3 = f68Var.d;
                    if ((f68Var.a & 1) == 1 && jd8Var.c == 0) {
                        i3 += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        tf3Var.h(i3, false);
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
                jd8Var.c(jd8Var.c + a);
                try {
                    tf3Var.f(jd8Var.a, jd8Var.c, a, false);
                    jd8Var.M(jd8Var.c + a);
                    this.e = f68Var.f[i4 + (-1)] != 255;
                } catch (EOFException unused2) {
                }
            }
            if (i4 == f68Var.c) {
                i4 = -1;
            }
            this.c = i4;
        }
        return true;
    }
}
