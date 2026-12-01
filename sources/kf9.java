// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kf9 {
    public final fh0 a;
    public final int b;
    public final fh0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public kf9(fh0 fh0Var, fh0 fh0Var2, int i) {
        this.a = fh0Var;
        this.b = i;
        this.c = fh0Var2;
    }

    public static void b(fh0 fh0Var) {
        byte b = fh0Var.n;
        if (b == 2) {
            x1f.p(b == 2);
            fh0Var.n = (byte) 1;
            fh0Var.x();
        }
    }

    public static boolean k(fh0 fh0Var) {
        return fh0Var.n != 0;
    }

    public static void o(fh0 fh0Var, long j) {
        fh0Var.E = true;
        if (fh0Var instanceof zqb) {
            zqb zqbVar = (zqb) fh0Var;
            x1f.p(zqbVar.E);
            zqbVar.c0 = j;
        }
    }

    public final void a(fh0 fh0Var, ld3 ld3Var) {
        x1f.p(this.a == fh0Var || this.c == fh0Var);
        if (k(fh0Var)) {
            if (fh0Var == ((fh0) ld3Var.e)) {
                ld3Var.f = null;
                ld3Var.e = null;
                ld3Var.a = true;
            }
            b(fh0Var);
            x1f.p(fh0Var.n == 1);
            fh0Var.c.g();
            fh0Var.n = (byte) 0;
            fh0Var.r = null;
            fh0Var.s = null;
            fh0Var.E = false;
            fh0Var.q();
            fh0Var.H = null;
            fh0Var.I = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        fh0 fh0Var = this.c;
        return (k ? 1 : 0) + ((fh0Var == null || !k(fh0Var)) ? 0 : 1);
    }

    public final fh0 d(dx6 dx6Var) {
        tx9 tx9Var;
        if (dx6Var == null || (tx9Var = dx6Var.c[this.b]) == null) {
            return null;
        }
        fh0 fh0Var = this.a;
        if (fh0Var.r == tx9Var) {
            return fh0Var;
        }
        fh0 fh0Var2 = this.c;
        if (fh0Var2 == null || fh0Var2.r != tx9Var) {
            return null;
        }
        return fh0Var2;
    }

    public final boolean e(dx6 dx6Var, fh0 fh0Var) {
        if (fh0Var == null) {
            return true;
        }
        tx9[] tx9VarArr = dx6Var.c;
        int i = this.b;
        tx9 tx9Var = tx9VarArr[i];
        tx9 tx9Var2 = fh0Var.r;
        if (tx9Var2 == null) {
            return true;
        }
        if (tx9Var2 == tx9Var) {
            if (tx9Var == null || fh0Var.m()) {
                return true;
            }
            dx6 dx6Var2 = dx6Var.m;
            if (dx6Var.g.f && dx6Var2 != null && dx6Var2.e && ((fh0Var instanceof zqb) || (fh0Var instanceof lj7) || fh0Var.y >= dx6Var2.e())) {
                return true;
            }
        }
        do {
            dx6Var = dx6Var.m;
            if (dx6Var == null) {
                return false;
            }
        } while (!Objects.equals(dx6Var.c[i], fh0Var.r));
        return true;
    }

    public final boolean f() {
        fh0 fh0Var = this.a;
        boolean n = k(fh0Var) ? fh0Var.n() : true;
        fh0 fh0Var2 = this.c;
        return (fh0Var2 == null || fh0Var2.n == 0) ? n : n & fh0Var2.n();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(dx6 dx6Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(dx6Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(dx6Var) == this.c);
    }

    public final boolean i(dx6 dx6Var) {
        return d(dx6Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        fh0 fh0Var = this.c;
        fh0Var.getClass();
        return fh0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                fh0 fh0Var = this.a;
                x1f.p(fh0Var.n == 0);
                fh0Var.c.g();
                fh0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            fh0 fh0Var2 = this.c;
            fh0Var2.getClass();
            x1f.p(fh0Var2.n == 0);
            fh0Var2.c.g();
            fh0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(fh0 fh0Var, dx6 dx6Var, g7c g7cVar, ld3 ld3Var) {
        fh0 fh0Var2;
        byte b;
        byte b2;
        tx9[] tx9VarArr = dx6Var.c;
        if (fh0Var == null || fh0Var.n == 0 || (fh0Var == (fh0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (fh0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        tx9 tx9Var = fh0Var.r;
        int i = this.b;
        Object[] objArr = tx9Var != tx9VarArr[i];
        boolean q = g7cVar.q(i);
        if (!q || objArr != false) {
            if (!fh0Var.E) {
                l84 l84Var = ((l84[]) g7cVar.d)[i];
                int length = l84Var != null ? l84Var.length() : 0;
                kq4[] kq4VarArr = new kq4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    l84Var.getClass();
                    kq4VarArr[i2] = l84Var.i(i2);
                }
                tx9 tx9Var2 = tx9VarArr[i];
                tx9Var2.getClass();
                fh0Var.C(kq4VarArr, tx9Var2, dx6Var.e(), dx6Var.p, dx6Var.g.a);
                return 3;
            }
            if (!fh0Var.n()) {
                return 0;
            }
            a(fh0Var, ld3Var);
            if (!q || g()) {
                l(fh0Var == fh0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        fh0 fh0Var = this.c;
        if (fh0Var == null || fh0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        fh0 fh0Var = this.a;
        byte b2 = fh0Var.n;
        if (b2 == 1 && this.d != 5) {
            x1f.p(b2 == 1);
            fh0Var.n = (byte) 2;
            fh0Var.w();
            return;
        }
        fh0 fh0Var2 = this.c;
        if (fh0Var2 == null || (b = fh0Var2.n) != 1 || this.d == 4) {
            return;
        }
        x1f.p(b == 1);
        fh0Var2.n = (byte) 2;
        fh0Var2.w();
    }
}
