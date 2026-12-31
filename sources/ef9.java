// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ef9 {
    public final oi0 a;
    public final int b;
    public final oi0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public ef9(oi0 oi0Var, oi0 oi0Var2, int i) {
        this.a = oi0Var;
        this.b = i;
        this.c = oi0Var2;
    }

    public static void b(oi0 oi0Var) {
        byte b = oi0Var.n;
        if (b == 2) {
            a7i.q(b == 2);
            oi0Var.n = (byte) 1;
            oi0Var.x();
        }
    }

    public static boolean k(oi0 oi0Var) {
        return oi0Var.n != 0;
    }

    public static void o(oi0 oi0Var, long j) {
        oi0Var.H = true;
        if (oi0Var instanceof vse) {
            vse vseVar = (vse) oi0Var;
            a7i.q(vseVar.H);
            vseVar.f0 = j;
        }
    }

    public final void a(oi0 oi0Var, gd3 gd3Var) {
        a7i.q(this.a == oi0Var || this.c == oi0Var);
        if (k(oi0Var)) {
            if (oi0Var == ((oi0) gd3Var.e)) {
                gd3Var.f = null;
                gd3Var.e = null;
                gd3Var.a = true;
            }
            b(oi0Var);
            a7i.q(oi0Var.n == 1);
            oi0Var.c.j();
            oi0Var.n = (byte) 0;
            oi0Var.r = null;
            oi0Var.s = null;
            oi0Var.H = false;
            oi0Var.o();
            oi0Var.K = null;
            oi0Var.L = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        oi0 oi0Var = this.c;
        return (k ? 1 : 0) + ((oi0Var == null || !k(oi0Var)) ? 0 : 1);
    }

    public final oi0 d(qx6 qx6Var) {
        ax9 ax9Var;
        if (qx6Var == null || (ax9Var = qx6Var.c[this.b]) == null) {
            return null;
        }
        oi0 oi0Var = this.a;
        if (oi0Var.r == ax9Var) {
            return oi0Var;
        }
        oi0 oi0Var2 = this.c;
        if (oi0Var2 == null || oi0Var2.r != ax9Var) {
            return null;
        }
        return oi0Var2;
    }

    public final boolean e(qx6 qx6Var, oi0 oi0Var) {
        if (oi0Var == null) {
            return true;
        }
        ax9[] ax9VarArr = qx6Var.c;
        int i = this.b;
        ax9 ax9Var = ax9VarArr[i];
        ax9 ax9Var2 = oi0Var.r;
        if (ax9Var2 == null) {
            return true;
        }
        if (ax9Var2 == ax9Var) {
            if (ax9Var == null || oi0Var.k()) {
                return true;
            }
            qx6 qx6Var2 = qx6Var.m;
            if (qx6Var.g.f && qx6Var2 != null && qx6Var2.e && ((oi0Var instanceof vse) || (oi0Var instanceof nj7) || oi0Var.y >= qx6Var2.e())) {
                return true;
            }
        }
        do {
            qx6Var = qx6Var.m;
            if (qx6Var == null) {
                return false;
            }
        } while (!Objects.equals(qx6Var.c[i], oi0Var.r));
        return true;
    }

    public final boolean f() {
        oi0 oi0Var = this.a;
        boolean l = k(oi0Var) ? oi0Var.l() : true;
        oi0 oi0Var2 = this.c;
        return (oi0Var2 == null || oi0Var2.n == 0) ? l : l & oi0Var2.l();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(qx6 qx6Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(qx6Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(qx6Var) == this.c);
    }

    public final boolean i(qx6 qx6Var) {
        return d(qx6Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        oi0 oi0Var = this.c;
        oi0Var.getClass();
        return oi0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                oi0 oi0Var = this.a;
                a7i.q(oi0Var.n == 0);
                oi0Var.c.j();
                oi0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            oi0 oi0Var2 = this.c;
            oi0Var2.getClass();
            a7i.q(oi0Var2.n == 0);
            oi0Var2.c.j();
            oi0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(oi0 oi0Var, qx6 qx6Var, mo6 mo6Var, gd3 gd3Var) {
        oi0 oi0Var2;
        byte b;
        byte b2;
        ax9[] ax9VarArr = qx6Var.c;
        if (oi0Var == null || oi0Var.n == 0 || (oi0Var == (oi0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (oi0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        ax9 ax9Var = oi0Var.r;
        int i = this.b;
        Object[] objArr = ax9Var != ax9VarArr[i];
        boolean u = mo6Var.u(i);
        if (!u || objArr != false) {
            if (!oi0Var.H) {
                r84 r84Var = ((r84[]) mo6Var.d)[i];
                int length = r84Var != null ? r84Var.length() : 0;
                qq4[] qq4VarArr = new qq4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    r84Var.getClass();
                    qq4VarArr[i2] = r84Var.i(i2);
                }
                ax9 ax9Var2 = ax9VarArr[i];
                ax9Var2.getClass();
                oi0Var.C(qq4VarArr, ax9Var2, qx6Var.e(), qx6Var.p, qx6Var.g.a);
                return 3;
            }
            if (!oi0Var.l()) {
                return 0;
            }
            a(oi0Var, gd3Var);
            if (!u || g()) {
                l(oi0Var == oi0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        oi0 oi0Var = this.c;
        if (oi0Var == null || oi0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        oi0 oi0Var = this.a;
        byte b2 = oi0Var.n;
        if (b2 == 1 && this.d != 5) {
            a7i.q(b2 == 1);
            oi0Var.n = (byte) 2;
            oi0Var.w();
            return;
        }
        oi0 oi0Var2 = this.c;
        if (oi0Var2 == null || (b = oi0Var2.n) != 1 || this.d == 4) {
            return;
        }
        a7i.q(b == 1);
        oi0Var2.n = (byte) 2;
        oi0Var2.w();
    }
}
