// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hr9 {
    public final qj0 a;
    public final int b;
    public final qj0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public hr9(qj0 qj0Var, qj0 qj0Var2, int i) {
        this.a = qj0Var;
        this.b = i;
        this.c = qj0Var2;
    }

    public static void b(qj0 qj0Var) {
        byte b = qj0Var.n;
        if (b == 2) {
            tjf.q(b == 2);
            qj0Var.n = (byte) 1;
            qj0Var.x();
        }
    }

    public static boolean k(qj0 qj0Var) {
        return qj0Var.n != 0;
    }

    public static void o(qj0 qj0Var, long j) {
        qj0Var.H = true;
        if (qj0Var instanceof a5c) {
            a5c a5cVar = (a5c) qj0Var;
            tjf.q(a5cVar.H);
            a5cVar.f0 = j;
        }
    }

    public final void a(qj0 qj0Var, xh3 xh3Var) {
        tjf.q(this.a == qj0Var || this.c == qj0Var);
        if (k(qj0Var)) {
            if (qj0Var == ((qj0) xh3Var.e)) {
                xh3Var.f = null;
                xh3Var.e = null;
                xh3Var.a = true;
            }
            b(qj0Var);
            tjf.q(qj0Var.n == 1);
            qj0Var.c.k();
            qj0Var.n = (byte) 0;
            qj0Var.r = null;
            qj0Var.s = null;
            qj0Var.H = false;
            qj0Var.o();
            qj0Var.K = null;
            qj0Var.L = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        qj0 qj0Var = this.c;
        return (k ? 1 : 0) + ((qj0Var == null || !k(qj0Var)) ? 0 : 1);
    }

    public final qj0 d(v67 v67Var) {
        caa caaVar;
        if (v67Var == null || (caaVar = v67Var.c[this.b]) == null) {
            return null;
        }
        qj0 qj0Var = this.a;
        if (qj0Var.r == caaVar) {
            return qj0Var;
        }
        qj0 qj0Var2 = this.c;
        if (qj0Var2 == null || qj0Var2.r != caaVar) {
            return null;
        }
        return qj0Var2;
    }

    public final boolean e(v67 v67Var, qj0 qj0Var) {
        if (qj0Var == null) {
            return true;
        }
        caa[] caaVarArr = v67Var.c;
        int i = this.b;
        caa caaVar = caaVarArr[i];
        caa caaVar2 = qj0Var.r;
        if (caaVar2 == null) {
            return true;
        }
        if (caaVar2 == caaVar) {
            if (caaVar == null || qj0Var.k()) {
                return true;
            }
            v67 v67Var2 = v67Var.m;
            if (v67Var.g.f && v67Var2 != null && v67Var2.e && ((qj0Var instanceof a5c) || (qj0Var instanceof ht7) || qj0Var.y >= v67Var2.e())) {
                return true;
            }
        }
        do {
            v67Var = v67Var.m;
            if (v67Var == null) {
                return false;
            }
        } while (!Objects.equals(v67Var.c[i], qj0Var.r));
        return true;
    }

    public final boolean f() {
        qj0 qj0Var = this.a;
        boolean l = k(qj0Var) ? qj0Var.l() : true;
        qj0 qj0Var2 = this.c;
        return (qj0Var2 == null || qj0Var2.n == 0) ? l : l & qj0Var2.l();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(v67 v67Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(v67Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(v67Var) == this.c);
    }

    public final boolean i(v67 v67Var) {
        return d(v67Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        qj0 qj0Var = this.c;
        qj0Var.getClass();
        return qj0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                qj0 qj0Var = this.a;
                tjf.q(qj0Var.n == 0);
                qj0Var.c.k();
                qj0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            qj0 qj0Var2 = this.c;
            qj0Var2.getClass();
            tjf.q(qj0Var2.n == 0);
            qj0Var2.c.k();
            qj0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(qj0 qj0Var, v67 v67Var, rlc rlcVar, xh3 xh3Var) {
        qj0 qj0Var2;
        byte b;
        byte b2;
        caa[] caaVarArr = v67Var.c;
        if (qj0Var == null || qj0Var.n == 0 || (qj0Var == (qj0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (qj0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        caa caaVar = qj0Var.r;
        int i = this.b;
        Object[] objArr = caaVar != caaVarArr[i];
        boolean q = rlcVar.q(i);
        if (!q || objArr != false) {
            if (!qj0Var.H) {
                le4 le4Var = ((le4[]) rlcVar.d)[i];
                int length = le4Var != null ? le4Var.length() : 0;
                gx4[] gx4VarArr = new gx4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    le4Var.getClass();
                    gx4VarArr[i2] = le4Var.i(i2);
                }
                caa caaVar2 = caaVarArr[i];
                caaVar2.getClass();
                qj0Var.C(gx4VarArr, caaVar2, v67Var.e(), v67Var.p, v67Var.g.a);
                return 3;
            }
            if (!qj0Var.l()) {
                return 0;
            }
            a(qj0Var, xh3Var);
            if (!q || g()) {
                l(qj0Var == qj0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        qj0 qj0Var = this.c;
        if (qj0Var == null || qj0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        qj0 qj0Var = this.a;
        byte b2 = qj0Var.n;
        if (b2 == 1 && this.d != 5) {
            tjf.q(b2 == 1);
            qj0Var.n = (byte) 2;
            qj0Var.w();
            return;
        }
        qj0 qj0Var2 = this.c;
        if (qj0Var2 == null || (b = qj0Var2.n) != 1 || this.d == 4) {
            return;
        }
        tjf.q(b == 1);
        qj0Var2.n = (byte) 2;
        qj0Var2.w();
    }
}
