// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cr9 {
    public final nj0 a;
    public final int b;
    public final nj0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public cr9(nj0 nj0Var, nj0 nj0Var2, int i) {
        this.a = nj0Var;
        this.b = i;
        this.c = nj0Var2;
    }

    public static void b(nj0 nj0Var) {
        byte b = nj0Var.n;
        if (b == 2) {
            v2h.q(b == 2);
            nj0Var.n = (byte) 1;
            nj0Var.x();
        }
    }

    public static boolean k(nj0 nj0Var) {
        return nj0Var.n != 0;
    }

    public static void o(nj0 nj0Var, long j) {
        nj0Var.H = true;
        if (nj0Var instanceof cod) {
            cod codVar = (cod) nj0Var;
            v2h.q(codVar.H);
            codVar.f0 = j;
        }
    }

    public final void a(nj0 nj0Var, qh3 qh3Var) {
        v2h.q(this.a == nj0Var || this.c == nj0Var);
        if (k(nj0Var)) {
            if (nj0Var == ((nj0) qh3Var.e)) {
                qh3Var.f = null;
                qh3Var.e = null;
                qh3Var.a = true;
            }
            b(nj0Var);
            v2h.q(nj0Var.n == 1);
            nj0Var.c.k();
            nj0Var.n = (byte) 0;
            nj0Var.r = null;
            nj0Var.s = null;
            nj0Var.H = false;
            nj0Var.p();
            nj0Var.K = null;
            nj0Var.L = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        nj0 nj0Var = this.c;
        return (k ? 1 : 0) + ((nj0Var == null || !k(nj0Var)) ? 0 : 1);
    }

    public final nj0 d(p67 p67Var) {
        v9a v9aVar;
        if (p67Var == null || (v9aVar = p67Var.c[this.b]) == null) {
            return null;
        }
        nj0 nj0Var = this.a;
        if (nj0Var.r == v9aVar) {
            return nj0Var;
        }
        nj0 nj0Var2 = this.c;
        if (nj0Var2 == null || nj0Var2.r != v9aVar) {
            return null;
        }
        return nj0Var2;
    }

    public final boolean e(p67 p67Var, nj0 nj0Var) {
        if (nj0Var == null) {
            return true;
        }
        v9a[] v9aVarArr = p67Var.c;
        int i = this.b;
        v9a v9aVar = v9aVarArr[i];
        v9a v9aVar2 = nj0Var.r;
        if (v9aVar2 == null) {
            return true;
        }
        if (v9aVar2 == v9aVar) {
            if (v9aVar == null || nj0Var.j()) {
                return true;
            }
            p67 p67Var2 = p67Var.m;
            if (p67Var.g.f && p67Var2 != null && p67Var2.e && ((nj0Var instanceof cod) || (nj0Var instanceof dt7) || nj0Var.y >= p67Var2.e())) {
                return true;
            }
        }
        do {
            p67Var = p67Var.m;
            if (p67Var == null) {
                return false;
            }
        } while (!Objects.equals(p67Var.c[i], nj0Var.r));
        return true;
    }

    public final boolean f() {
        nj0 nj0Var = this.a;
        boolean l = k(nj0Var) ? nj0Var.l() : true;
        nj0 nj0Var2 = this.c;
        return (nj0Var2 == null || nj0Var2.n == 0) ? l : l & nj0Var2.l();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(p67 p67Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(p67Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(p67Var) == this.c);
    }

    public final boolean i(p67 p67Var) {
        return d(p67Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        nj0 nj0Var = this.c;
        nj0Var.getClass();
        return nj0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                nj0 nj0Var = this.a;
                v2h.q(nj0Var.n == 0);
                nj0Var.c.k();
                nj0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            nj0 nj0Var2 = this.c;
            nj0Var2.getClass();
            v2h.q(nj0Var2.n == 0);
            nj0Var2.c.k();
            nj0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(nj0 nj0Var, p67 p67Var, s4e s4eVar, qh3 qh3Var) {
        nj0 nj0Var2;
        byte b;
        byte b2;
        v9a[] v9aVarArr = p67Var.c;
        if (nj0Var == null || nj0Var.n == 0 || (nj0Var == (nj0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (nj0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        v9a v9aVar = nj0Var.r;
        int i = this.b;
        Object[] objArr = v9aVar != v9aVarArr[i];
        boolean q = s4eVar.q(i);
        if (!q || objArr != false) {
            if (!nj0Var.H) {
                fe4 fe4Var = ((fe4[]) s4eVar.d)[i];
                int length = fe4Var != null ? fe4Var.length() : 0;
                bx4[] bx4VarArr = new bx4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    fe4Var.getClass();
                    bx4VarArr[i2] = fe4Var.i(i2);
                }
                v9a v9aVar2 = v9aVarArr[i];
                v9aVar2.getClass();
                nj0Var.C(bx4VarArr, v9aVar2, p67Var.e(), p67Var.p, p67Var.g.a);
                return 3;
            }
            if (!nj0Var.l()) {
                return 0;
            }
            a(nj0Var, qh3Var);
            if (!q || g()) {
                l(nj0Var == nj0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        nj0 nj0Var = this.c;
        if (nj0Var == null || nj0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        nj0 nj0Var = this.a;
        byte b2 = nj0Var.n;
        if (b2 == 1 && this.d != 5) {
            v2h.q(b2 == 1);
            nj0Var.n = (byte) 2;
            nj0Var.w();
            return;
        }
        nj0 nj0Var2 = this.c;
        if (nj0Var2 == null || (b = nj0Var2.n) != 1 || this.d == 4) {
            return;
        }
        v2h.q(b == 1);
        nj0Var2.n = (byte) 2;
        nj0Var2.w();
    }
}
