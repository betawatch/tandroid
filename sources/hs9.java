// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hs9 {
    public final qj0 a;
    public final int b;
    public final qj0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public hs9(qj0 qj0Var, qj0 qj0Var2, int i) {
        this.a = qj0Var;
        this.b = i;
        this.c = qj0Var2;
    }

    public static void b(qj0 qj0Var) {
        byte b = qj0Var.n;
        if (b == 2) {
            alf.q(b == 2);
            qj0Var.n = (byte) 1;
            qj0Var.x();
        }
    }

    public static boolean k(qj0 qj0Var) {
        return qj0Var.n != 0;
    }

    public static void o(qj0 qj0Var, long j) {
        qj0Var.H = true;
        if (qj0Var instanceof h6c) {
            h6c h6cVar = (h6c) qj0Var;
            alf.q(h6cVar.H);
            h6cVar.f0 = j;
        }
    }

    public final void a(qj0 qj0Var, zh3 zh3Var) {
        alf.q(this.a == qj0Var || this.c == qj0Var);
        if (k(qj0Var)) {
            if (qj0Var == ((qj0) zh3Var.e)) {
                zh3Var.f = null;
                zh3Var.e = null;
                zh3Var.a = true;
            }
            b(qj0Var);
            alf.q(qj0Var.n == 1);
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

    public final qj0 d(k77 k77Var) {
        cba cbaVar;
        if (k77Var == null || (cbaVar = k77Var.c[this.b]) == null) {
            return null;
        }
        qj0 qj0Var = this.a;
        if (qj0Var.r == cbaVar) {
            return qj0Var;
        }
        qj0 qj0Var2 = this.c;
        if (qj0Var2 == null || qj0Var2.r != cbaVar) {
            return null;
        }
        return qj0Var2;
    }

    public final boolean e(k77 k77Var, qj0 qj0Var) {
        if (qj0Var == null) {
            return true;
        }
        cba[] cbaVarArr = k77Var.c;
        int i = this.b;
        cba cbaVar = cbaVarArr[i];
        cba cbaVar2 = qj0Var.r;
        if (cbaVar2 == null) {
            return true;
        }
        if (cbaVar2 == cbaVar) {
            if (cbaVar == null || qj0Var.k()) {
                return true;
            }
            k77 k77Var2 = k77Var.m;
            if (k77Var.g.f && k77Var2 != null && k77Var2.e && ((qj0Var instanceof h6c) || (qj0Var instanceof vt7) || qj0Var.y >= k77Var2.e())) {
                return true;
            }
        }
        do {
            k77Var = k77Var.m;
            if (k77Var == null) {
                return false;
            }
        } while (!Objects.equals(k77Var.c[i], qj0Var.r));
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

    public final boolean h(k77 k77Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(k77Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(k77Var) == this.c);
    }

    public final boolean i(k77 k77Var) {
        return d(k77Var) != null;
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
                alf.q(qj0Var.n == 0);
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
            alf.q(qj0Var2.n == 0);
            qj0Var2.c.k();
            qj0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(qj0 qj0Var, k77 k77Var, dy6 dy6Var, zh3 zh3Var) {
        qj0 qj0Var2;
        byte b;
        byte b2;
        cba[] cbaVarArr = k77Var.c;
        if (qj0Var == null || qj0Var.n == 0 || (qj0Var == (qj0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (qj0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        cba cbaVar = qj0Var.r;
        int i = this.b;
        Object[] objArr = cbaVar != cbaVarArr[i];
        boolean r = dy6Var.r(i);
        if (!r || objArr != false) {
            if (!qj0Var.H) {
                ne4 ne4Var = ((ne4[]) dy6Var.d)[i];
                int length = ne4Var != null ? ne4Var.length() : 0;
                ix4[] ix4VarArr = new ix4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    ne4Var.getClass();
                    ix4VarArr[i2] = ne4Var.i(i2);
                }
                cba cbaVar2 = cbaVarArr[i];
                cbaVar2.getClass();
                qj0Var.C(ix4VarArr, cbaVar2, k77Var.e(), k77Var.p, k77Var.g.a);
                return 3;
            }
            if (!qj0Var.l()) {
                return 0;
            }
            a(qj0Var, zh3Var);
            if (!r || g()) {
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
            alf.q(b2 == 1);
            qj0Var.n = (byte) 2;
            qj0Var.w();
            return;
        }
        qj0 qj0Var2 = this.c;
        if (qj0Var2 == null || (b = qj0Var2.n) != 1 || this.d == 4) {
            return;
        }
        alf.q(b == 1);
        qj0Var2.n = (byte) 2;
        qj0Var2.w();
    }
}
