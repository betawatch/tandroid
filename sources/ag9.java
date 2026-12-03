// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ag9 {
    public final sh0 a;
    public final int b;
    public final sh0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public ag9(sh0 sh0Var, sh0 sh0Var2, int i) {
        this.a = sh0Var;
        this.b = i;
        this.c = sh0Var2;
    }

    public static void b(sh0 sh0Var) {
        byte b = sh0Var.n;
        if (b == 2) {
            v2f.p(b == 2);
            sh0Var.n = (byte) 1;
            sh0Var.x();
        }
    }

    public static boolean k(sh0 sh0Var) {
        return sh0Var.n != 0;
    }

    public static void o(sh0 sh0Var, long j) {
        sh0Var.E = true;
        if (sh0Var instanceof trb) {
            trb trbVar = (trb) sh0Var;
            v2f.p(trbVar.E);
            trbVar.c0 = j;
        }
    }

    public final void a(sh0 sh0Var, ee3 ee3Var) {
        v2f.p(this.a == sh0Var || this.c == sh0Var);
        if (k(sh0Var)) {
            if (sh0Var == ((sh0) ee3Var.e)) {
                ee3Var.f = null;
                ee3Var.e = null;
                ee3Var.a = true;
            }
            b(sh0Var);
            v2f.p(sh0Var.n == 1);
            sh0Var.c.i();
            sh0Var.n = (byte) 0;
            sh0Var.r = null;
            sh0Var.s = null;
            sh0Var.E = false;
            sh0Var.q();
            sh0Var.H = null;
            sh0Var.I = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        sh0 sh0Var = this.c;
        return (k ? 1 : 0) + ((sh0Var == null || !k(sh0Var)) ? 0 : 1);
    }

    public final sh0 d(ux6 ux6Var) {
        jy9 jy9Var;
        if (ux6Var == null || (jy9Var = ux6Var.c[this.b]) == null) {
            return null;
        }
        sh0 sh0Var = this.a;
        if (sh0Var.r == jy9Var) {
            return sh0Var;
        }
        sh0 sh0Var2 = this.c;
        if (sh0Var2 == null || sh0Var2.r != jy9Var) {
            return null;
        }
        return sh0Var2;
    }

    public final boolean e(ux6 ux6Var, sh0 sh0Var) {
        if (sh0Var == null) {
            return true;
        }
        jy9[] jy9VarArr = ux6Var.c;
        int i = this.b;
        jy9 jy9Var = jy9VarArr[i];
        jy9 jy9Var2 = sh0Var.r;
        if (jy9Var2 == null) {
            return true;
        }
        if (jy9Var2 == jy9Var) {
            if (jy9Var == null || sh0Var.m()) {
                return true;
            }
            ux6 ux6Var2 = ux6Var.m;
            if (ux6Var.g.f && ux6Var2 != null && ux6Var2.e && ((sh0Var instanceof trb) || (sh0Var instanceof ek7) || sh0Var.y >= ux6Var2.e())) {
                return true;
            }
        }
        do {
            ux6Var = ux6Var.m;
            if (ux6Var == null) {
                return false;
            }
        } while (!Objects.equals(ux6Var.c[i], sh0Var.r));
        return true;
    }

    public final boolean f() {
        sh0 sh0Var = this.a;
        boolean n = k(sh0Var) ? sh0Var.n() : true;
        sh0 sh0Var2 = this.c;
        return (sh0Var2 == null || sh0Var2.n == 0) ? n : n & sh0Var2.n();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(ux6 ux6Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(ux6Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(ux6Var) == this.c);
    }

    public final boolean i(ux6 ux6Var) {
        return d(ux6Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        sh0 sh0Var = this.c;
        sh0Var.getClass();
        return sh0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                sh0 sh0Var = this.a;
                v2f.p(sh0Var.n == 0);
                sh0Var.c.i();
                sh0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            sh0 sh0Var2 = this.c;
            sh0Var2.getClass();
            v2f.p(sh0Var2.n == 0);
            sh0Var2.c.i();
            sh0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(sh0 sh0Var, ux6 ux6Var, a8c a8cVar, ee3 ee3Var) {
        sh0 sh0Var2;
        byte b;
        byte b2;
        jy9[] jy9VarArr = ux6Var.c;
        if (sh0Var == null || sh0Var.n == 0 || (sh0Var == (sh0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (sh0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        jy9 jy9Var = sh0Var.r;
        int i = this.b;
        Object[] objArr = jy9Var != jy9VarArr[i];
        boolean q = a8cVar.q(i);
        if (!q || objArr != false) {
            if (!sh0Var.E) {
                f94 f94Var = ((f94[]) a8cVar.d)[i];
                int length = f94Var != null ? f94Var.length() : 0;
                cr4[] cr4VarArr = new cr4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    f94Var.getClass();
                    cr4VarArr[i2] = f94Var.i(i2);
                }
                jy9 jy9Var2 = jy9VarArr[i];
                jy9Var2.getClass();
                sh0Var.C(cr4VarArr, jy9Var2, ux6Var.e(), ux6Var.p, ux6Var.g.a);
                return 3;
            }
            if (!sh0Var.n()) {
                return 0;
            }
            a(sh0Var, ee3Var);
            if (!q || g()) {
                l(sh0Var == sh0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        sh0 sh0Var = this.c;
        if (sh0Var == null || sh0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        sh0 sh0Var = this.a;
        byte b2 = sh0Var.n;
        if (b2 == 1 && this.d != 5) {
            v2f.p(b2 == 1);
            sh0Var.n = (byte) 2;
            sh0Var.w();
            return;
        }
        sh0 sh0Var2 = this.c;
        if (sh0Var2 == null || (b = sh0Var2.n) != 1 || this.d == 4) {
            return;
        }
        v2f.p(b == 1);
        sh0Var2.n = (byte) 2;
        sh0Var2.w();
    }
}
