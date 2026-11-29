// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jd9 {
    public final vh0 a;
    public final int b;
    public final vh0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public jd9(vh0 vh0Var, vh0 vh0Var2, int i) {
        this.a = vh0Var;
        this.b = i;
        this.c = vh0Var2;
    }

    public static void b(vh0 vh0Var) {
        byte b = vh0Var.n;
        if (b == 2) {
            kze.p(b == 2);
            vh0Var.n = (byte) 1;
            vh0Var.x();
        }
    }

    public static boolean k(vh0 vh0Var) {
        return vh0Var.n != 0;
    }

    public static void o(vh0 vh0Var, long j) {
        vh0Var.E = true;
        if (vh0Var instanceof xob) {
            xob xobVar = (xob) vh0Var;
            kze.p(xobVar.E);
            xobVar.c0 = j;
        }
    }

    public final void a(vh0 vh0Var, nd3 nd3Var) {
        kze.p(this.a == vh0Var || this.c == vh0Var);
        if (k(vh0Var)) {
            if (vh0Var == ((vh0) nd3Var.e)) {
                nd3Var.f = null;
                nd3Var.e = null;
                nd3Var.a = true;
            }
            b(vh0Var);
            kze.p(vh0Var.n == 1);
            vh0Var.c.h();
            vh0Var.n = (byte) 0;
            vh0Var.r = null;
            vh0Var.s = null;
            vh0Var.E = false;
            vh0Var.q();
            vh0Var.H = null;
            vh0Var.I = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        vh0 vh0Var = this.c;
        return (k ? 1 : 0) + ((vh0Var == null || !k(vh0Var)) ? 0 : 1);
    }

    public final vh0 d(wv6 wv6Var) {
        tv9 tv9Var;
        if (wv6Var == null || (tv9Var = wv6Var.c[this.b]) == null) {
            return null;
        }
        vh0 vh0Var = this.a;
        if (vh0Var.r == tv9Var) {
            return vh0Var;
        }
        vh0 vh0Var2 = this.c;
        if (vh0Var2 == null || vh0Var2.r != tv9Var) {
            return null;
        }
        return vh0Var2;
    }

    public final boolean e(wv6 wv6Var, vh0 vh0Var) {
        if (vh0Var == null) {
            return true;
        }
        tv9[] tv9VarArr = wv6Var.c;
        int i = this.b;
        tv9 tv9Var = tv9VarArr[i];
        tv9 tv9Var2 = vh0Var.r;
        if (tv9Var2 == null) {
            return true;
        }
        if (tv9Var2 == tv9Var) {
            if (tv9Var == null || vh0Var.m()) {
                return true;
            }
            wv6 wv6Var2 = wv6Var.m;
            if (wv6Var.g.f && wv6Var2 != null && wv6Var2.e && ((vh0Var instanceof xob) || (vh0Var instanceof di7) || vh0Var.y >= wv6Var2.e())) {
                return true;
            }
        }
        do {
            wv6Var = wv6Var.m;
            if (wv6Var == null) {
                return false;
            }
        } while (!Objects.equals(wv6Var.c[i], vh0Var.r));
        return true;
    }

    public final boolean f() {
        vh0 vh0Var = this.a;
        boolean n = k(vh0Var) ? vh0Var.n() : true;
        vh0 vh0Var2 = this.c;
        return (vh0Var2 == null || vh0Var2.n == 0) ? n : n & vh0Var2.n();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(wv6 wv6Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(wv6Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(wv6Var) == this.c);
    }

    public final boolean i(wv6 wv6Var) {
        return d(wv6Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        vh0 vh0Var = this.c;
        vh0Var.getClass();
        return vh0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                vh0 vh0Var = this.a;
                kze.p(vh0Var.n == 0);
                vh0Var.c.h();
                vh0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            vh0 vh0Var2 = this.c;
            vh0Var2.getClass();
            kze.p(vh0Var2.n == 0);
            vh0Var2.c.h();
            vh0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(vh0 vh0Var, wv6 wv6Var, e5c e5cVar, nd3 nd3Var) {
        vh0 vh0Var2;
        byte b;
        byte b2;
        tv9[] tv9VarArr = wv6Var.c;
        if (vh0Var == null || vh0Var.n == 0 || (vh0Var == (vh0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (vh0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        tv9 tv9Var = vh0Var.r;
        int i = this.b;
        Object[] objArr = tv9Var != tv9VarArr[i];
        boolean q = e5cVar.q(i);
        if (!q || objArr != false) {
            if (!vh0Var.E) {
                h84 h84Var = ((h84[]) e5cVar.d)[i];
                int length = h84Var != null ? h84Var.length() : 0;
                np4[] np4VarArr = new np4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    h84Var.getClass();
                    np4VarArr[i2] = h84Var.i(i2);
                }
                tv9 tv9Var2 = tv9VarArr[i];
                tv9Var2.getClass();
                vh0Var.C(np4VarArr, tv9Var2, wv6Var.e(), wv6Var.p, wv6Var.g.a);
                return 3;
            }
            if (!vh0Var.n()) {
                return 0;
            }
            a(vh0Var, nd3Var);
            if (!q || g()) {
                l(vh0Var == vh0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        vh0 vh0Var = this.c;
        if (vh0Var == null || vh0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        vh0 vh0Var = this.a;
        byte b2 = vh0Var.n;
        if (b2 == 1 && this.d != 5) {
            kze.p(b2 == 1);
            vh0Var.n = (byte) 2;
            vh0Var.w();
            return;
        }
        vh0 vh0Var2 = this.c;
        if (vh0Var2 == null || (b = vh0Var2.n) != 1 || this.d == 4) {
            return;
        }
        kze.p(b == 1);
        vh0Var2.n = (byte) 2;
        vh0Var2.w();
    }
}
