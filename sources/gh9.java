// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gh9 {
    public final th0 a;
    public final int b;
    public final th0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public gh9(th0 th0Var, th0 th0Var2, int i) {
        this.a = th0Var;
        this.b = i;
        this.c = th0Var2;
    }

    public static void b(th0 th0Var) {
        byte b = th0Var.n;
        if (b == 2) {
            q4f.p(b == 2);
            th0Var.n = (byte) 1;
            th0Var.x();
        }
    }

    public static boolean k(th0 th0Var) {
        return th0Var.n != 0;
    }

    public static void o(th0 th0Var, long j) {
        th0Var.E = true;
        if (th0Var instanceof htb) {
            htb htbVar = (htb) th0Var;
            q4f.p(htbVar.E);
            htbVar.c0 = j;
        }
    }

    public final void a(th0 th0Var, ee3 ee3Var) {
        q4f.p(this.a == th0Var || this.c == th0Var);
        if (k(th0Var)) {
            if (th0Var == ((th0) ee3Var.e)) {
                ee3Var.f = null;
                ee3Var.e = null;
                ee3Var.a = true;
            }
            b(th0Var);
            q4f.p(th0Var.n == 1);
            th0Var.c.i();
            th0Var.n = (byte) 0;
            th0Var.r = null;
            th0Var.s = null;
            th0Var.E = false;
            th0Var.q();
            th0Var.H = null;
            th0Var.I = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        th0 th0Var = this.c;
        return (k ? 1 : 0) + ((th0Var == null || !k(th0Var)) ? 0 : 1);
    }

    public final th0 d(hy6 hy6Var) {
        rz9 rz9Var;
        if (hy6Var == null || (rz9Var = hy6Var.c[this.b]) == null) {
            return null;
        }
        th0 th0Var = this.a;
        if (th0Var.r == rz9Var) {
            return th0Var;
        }
        th0 th0Var2 = this.c;
        if (th0Var2 == null || th0Var2.r != rz9Var) {
            return null;
        }
        return th0Var2;
    }

    public final boolean e(hy6 hy6Var, th0 th0Var) {
        if (th0Var == null) {
            return true;
        }
        rz9[] rz9VarArr = hy6Var.c;
        int i = this.b;
        rz9 rz9Var = rz9VarArr[i];
        rz9 rz9Var2 = th0Var.r;
        if (rz9Var2 == null) {
            return true;
        }
        if (rz9Var2 == rz9Var) {
            if (rz9Var == null || th0Var.m()) {
                return true;
            }
            hy6 hy6Var2 = hy6Var.m;
            if (hy6Var.g.f && hy6Var2 != null && hy6Var2.e && ((th0Var instanceof htb) || (th0Var instanceof qk7) || th0Var.y >= hy6Var2.e())) {
                return true;
            }
        }
        do {
            hy6Var = hy6Var.m;
            if (hy6Var == null) {
                return false;
            }
        } while (!Objects.equals(hy6Var.c[i], th0Var.r));
        return true;
    }

    public final boolean f() {
        th0 th0Var = this.a;
        boolean n = k(th0Var) ? th0Var.n() : true;
        th0 th0Var2 = this.c;
        return (th0Var2 == null || th0Var2.n == 0) ? n : n & th0Var2.n();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(hy6 hy6Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(hy6Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(hy6Var) == this.c);
    }

    public final boolean i(hy6 hy6Var) {
        return d(hy6Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        th0 th0Var = this.c;
        th0Var.getClass();
        return th0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                th0 th0Var = this.a;
                q4f.p(th0Var.n == 0);
                th0Var.c.i();
                th0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            th0 th0Var2 = this.c;
            th0Var2.getClass();
            q4f.p(th0Var2.n == 0);
            th0Var2.c.i();
            th0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(th0 th0Var, hy6 hy6Var, p9c p9cVar, ee3 ee3Var) {
        th0 th0Var2;
        byte b;
        byte b2;
        rz9[] rz9VarArr = hy6Var.c;
        if (th0Var == null || th0Var.n == 0 || (th0Var == (th0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (th0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        rz9 rz9Var = th0Var.r;
        int i = this.b;
        Object[] objArr = rz9Var != rz9VarArr[i];
        boolean q = p9cVar.q(i);
        if (!q || objArr != false) {
            if (!th0Var.E) {
                f94 f94Var = ((f94[]) p9cVar.d)[i];
                int length = f94Var != null ? f94Var.length() : 0;
                mr4[] mr4VarArr = new mr4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    f94Var.getClass();
                    mr4VarArr[i2] = f94Var.i(i2);
                }
                rz9 rz9Var2 = rz9VarArr[i];
                rz9Var2.getClass();
                th0Var.C(mr4VarArr, rz9Var2, hy6Var.e(), hy6Var.p, hy6Var.g.a);
                return 3;
            }
            if (!th0Var.n()) {
                return 0;
            }
            a(th0Var, ee3Var);
            if (!q || g()) {
                l(th0Var == th0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        th0 th0Var = this.c;
        if (th0Var == null || th0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        th0 th0Var = this.a;
        byte b2 = th0Var.n;
        if (b2 == 1 && this.d != 5) {
            q4f.p(b2 == 1);
            th0Var.n = (byte) 2;
            th0Var.w();
            return;
        }
        th0 th0Var2 = this.c;
        if (th0Var2 == null || (b = th0Var2.n) != 1 || this.d == 4) {
            return;
        }
        q4f.p(b == 1);
        th0Var2.n = (byte) 2;
        th0Var2.w();
    }
}
