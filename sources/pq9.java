// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pq9 {
    public final qi0 a;
    public final int b;
    public final qi0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public pq9(qi0 qi0Var, qi0 qi0Var2, int i) {
        this.a = qi0Var;
        this.b = i;
        this.c = qi0Var2;
    }

    public static void b(qi0 qi0Var) {
        byte b = qi0Var.n;
        if (b == 2) {
            nif.q(b == 2);
            qi0Var.n = (byte) 1;
            qi0Var.x();
        }
    }

    public static boolean k(qi0 qi0Var) {
        return qi0Var.n != 0;
    }

    public static void o(qi0 qi0Var, long j) {
        qi0Var.H = true;
        if (qi0Var instanceof f4c) {
            f4c f4cVar = (f4c) qi0Var;
            nif.q(f4cVar.H);
            f4cVar.f0 = j;
        }
    }

    public final void a(qi0 qi0Var, vg3 vg3Var) {
        nif.q(this.a == qi0Var || this.c == qi0Var);
        if (k(qi0Var)) {
            if (qi0Var == ((qi0) vg3Var.e)) {
                vg3Var.f = null;
                vg3Var.e = null;
                vg3Var.a = true;
            }
            b(qi0Var);
            nif.q(qi0Var.n == 1);
            qi0Var.c.b();
            qi0Var.n = (byte) 0;
            qi0Var.r = null;
            qi0Var.s = null;
            qi0Var.H = false;
            qi0Var.o();
            qi0Var.K = null;
            qi0Var.L = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        qi0 qi0Var = this.c;
        return (k ? 1 : 0) + ((qi0Var == null || !k(qi0Var)) ? 0 : 1);
    }

    public final qi0 d(y57 y57Var) {
        o9a o9aVar;
        if (y57Var == null || (o9aVar = y57Var.c[this.b]) == null) {
            return null;
        }
        qi0 qi0Var = this.a;
        if (qi0Var.r == o9aVar) {
            return qi0Var;
        }
        qi0 qi0Var2 = this.c;
        if (qi0Var2 == null || qi0Var2.r != o9aVar) {
            return null;
        }
        return qi0Var2;
    }

    public final boolean e(y57 y57Var, qi0 qi0Var) {
        if (qi0Var == null) {
            return true;
        }
        o9a[] o9aVarArr = y57Var.c;
        int i = this.b;
        o9a o9aVar = o9aVarArr[i];
        o9a o9aVar2 = qi0Var.r;
        if (o9aVar2 == null) {
            return true;
        }
        if (o9aVar2 == o9aVar) {
            if (o9aVar == null || qi0Var.k()) {
                return true;
            }
            y57 y57Var2 = y57Var.m;
            if (y57Var.g.f && y57Var2 != null && y57Var2.e && ((qi0Var instanceof f4c) || (qi0Var instanceof js7) || qi0Var.y >= y57Var2.e())) {
                return true;
            }
        }
        do {
            y57Var = y57Var.m;
            if (y57Var == null) {
                return false;
            }
        } while (!Objects.equals(y57Var.c[i], qi0Var.r));
        return true;
    }

    public final boolean f() {
        qi0 qi0Var = this.a;
        boolean l = k(qi0Var) ? qi0Var.l() : true;
        qi0 qi0Var2 = this.c;
        return (qi0Var2 == null || qi0Var2.n == 0) ? l : l & qi0Var2.l();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(y57 y57Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(y57Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(y57Var) == this.c);
    }

    public final boolean i(y57 y57Var) {
        return d(y57Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        qi0 qi0Var = this.c;
        qi0Var.getClass();
        return qi0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                qi0 qi0Var = this.a;
                nif.q(qi0Var.n == 0);
                qi0Var.c.b();
                qi0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            qi0 qi0Var2 = this.c;
            qi0Var2.getClass();
            nif.q(qi0Var2.n == 0);
            qi0Var2.c.b();
            qi0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(qi0 qi0Var, y57 y57Var, sw6 sw6Var, vg3 vg3Var) {
        qi0 qi0Var2;
        byte b;
        byte b2;
        o9a[] o9aVarArr = y57Var.c;
        if (qi0Var == null || qi0Var.n == 0 || (qi0Var == (qi0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (qi0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        o9a o9aVar = qi0Var.r;
        int i = this.b;
        Object[] objArr = o9aVar != o9aVarArr[i];
        boolean r = sw6Var.r(i);
        if (!r || objArr != false) {
            if (!qi0Var.H) {
                id4 id4Var = ((id4[]) sw6Var.d)[i];
                int length = id4Var != null ? id4Var.length() : 0;
                ew4[] ew4VarArr = new ew4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    id4Var.getClass();
                    ew4VarArr[i2] = id4Var.i(i2);
                }
                o9a o9aVar2 = o9aVarArr[i];
                o9aVar2.getClass();
                qi0Var.C(ew4VarArr, o9aVar2, y57Var.e(), y57Var.p, y57Var.g.a);
                return 3;
            }
            if (!qi0Var.l()) {
                return 0;
            }
            a(qi0Var, vg3Var);
            if (!r || g()) {
                l(qi0Var == qi0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        qi0 qi0Var = this.c;
        if (qi0Var == null || qi0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        qi0 qi0Var = this.a;
        byte b2 = qi0Var.n;
        if (b2 == 1 && this.d != 5) {
            nif.q(b2 == 1);
            qi0Var.n = (byte) 2;
            qi0Var.w();
            return;
        }
        qi0 qi0Var2 = this.c;
        if (qi0Var2 == null || (b = qi0Var2.n) != 1 || this.d == 4) {
            return;
        }
        nif.q(b == 1);
        qi0Var2.n = (byte) 2;
        qi0Var2.w();
    }
}
