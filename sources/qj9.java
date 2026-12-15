// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qj9 {
    public final ei0 a;
    public final int b;
    public final ei0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public qj9(ei0 ei0Var, ei0 ei0Var2, int i) {
        this.a = ei0Var;
        this.b = i;
        this.c = ei0Var2;
    }

    public static void b(ei0 ei0Var) {
        byte b = ei0Var.n;
        if (b == 2) {
            k7f.p(b == 2);
            ei0Var.n = (byte) 1;
            ei0Var.x();
        }
    }

    public static boolean k(ei0 ei0Var) {
        return ei0Var.n != 0;
    }

    public static void o(ei0 ei0Var, long j) {
        ei0Var.E = true;
        if (ei0Var instanceof awb) {
            awb awbVar = (awb) ei0Var;
            k7f.p(awbVar.E);
            awbVar.c0 = j;
        }
    }

    public final void a(ei0 ei0Var, bf3 bf3Var) {
        k7f.p(this.a == ei0Var || this.c == ei0Var);
        if (k(ei0Var)) {
            if (ei0Var == ((ei0) bf3Var.e)) {
                bf3Var.f = null;
                bf3Var.e = null;
                bf3Var.a = true;
            }
            b(ei0Var);
            k7f.p(ei0Var.n == 1);
            ei0Var.c.h();
            ei0Var.n = (byte) 0;
            ei0Var.r = null;
            ei0Var.s = null;
            ei0Var.E = false;
            ei0Var.q();
            ei0Var.H = null;
            ei0Var.I = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        ei0 ei0Var = this.c;
        return (k ? 1 : 0) + ((ei0Var == null || !k(ei0Var)) ? 0 : 1);
    }

    public final ei0 d(d07 d07Var) {
        x1a x1aVar;
        if (d07Var == null || (x1aVar = d07Var.c[this.b]) == null) {
            return null;
        }
        ei0 ei0Var = this.a;
        if (ei0Var.r == x1aVar) {
            return ei0Var;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 == null || ei0Var2.r != x1aVar) {
            return null;
        }
        return ei0Var2;
    }

    public final boolean e(d07 d07Var, ei0 ei0Var) {
        if (ei0Var == null) {
            return true;
        }
        x1a[] x1aVarArr = d07Var.c;
        int i = this.b;
        x1a x1aVar = x1aVarArr[i];
        x1a x1aVar2 = ei0Var.r;
        if (x1aVar2 == null) {
            return true;
        }
        if (x1aVar2 == x1aVar) {
            if (x1aVar == null || ei0Var.m()) {
                return true;
            }
            d07 d07Var2 = d07Var.m;
            if (d07Var.g.f && d07Var2 != null && d07Var2.e && ((ei0Var instanceof awb) || (ei0Var instanceof pm7) || ei0Var.y >= d07Var2.e())) {
                return true;
            }
        }
        do {
            d07Var = d07Var.m;
            if (d07Var == null) {
                return false;
            }
        } while (!Objects.equals(d07Var.c[i], ei0Var.r));
        return true;
    }

    public final boolean f() {
        ei0 ei0Var = this.a;
        boolean n = k(ei0Var) ? ei0Var.n() : true;
        ei0 ei0Var2 = this.c;
        return (ei0Var2 == null || ei0Var2.n == 0) ? n : n & ei0Var2.n();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(d07 d07Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(d07Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(d07Var) == this.c);
    }

    public final boolean i(d07 d07Var) {
        return d(d07Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        ei0 ei0Var = this.c;
        ei0Var.getClass();
        return ei0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                ei0 ei0Var = this.a;
                k7f.p(ei0Var.n == 0);
                ei0Var.c.h();
                ei0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            ei0 ei0Var2 = this.c;
            ei0Var2.getClass();
            k7f.p(ei0Var2.n == 0);
            ei0Var2.c.h();
            ei0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(ei0 ei0Var, d07 d07Var, jcc jccVar, bf3 bf3Var) {
        ei0 ei0Var2;
        byte b;
        byte b2;
        x1a[] x1aVarArr = d07Var.c;
        if (ei0Var == null || ei0Var.n == 0 || (ei0Var == (ei0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (ei0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        x1a x1aVar = ei0Var.r;
        int i = this.b;
        Object[] objArr = x1aVar != x1aVarArr[i];
        boolean q = jccVar.q(i);
        if (!q || objArr != false) {
            if (!ei0Var.E) {
                ca4 ca4Var = ((ca4[]) jccVar.d)[i];
                int length = ca4Var != null ? ca4Var.length() : 0;
                hs4[] hs4VarArr = new hs4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    ca4Var.getClass();
                    hs4VarArr[i2] = ca4Var.i(i2);
                }
                x1a x1aVar2 = x1aVarArr[i];
                x1aVar2.getClass();
                ei0Var.C(hs4VarArr, x1aVar2, d07Var.e(), d07Var.p, d07Var.g.a);
                return 3;
            }
            if (!ei0Var.n()) {
                return 0;
            }
            a(ei0Var, bf3Var);
            if (!q || g()) {
                l(ei0Var == ei0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        ei0 ei0Var = this.c;
        if (ei0Var == null || ei0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        ei0 ei0Var = this.a;
        byte b2 = ei0Var.n;
        if (b2 == 1 && this.d != 5) {
            k7f.p(b2 == 1);
            ei0Var.n = (byte) 2;
            ei0Var.w();
            return;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 == null || (b = ei0Var2.n) != 1 || this.d == 4) {
            return;
        }
        k7f.p(b == 1);
        ei0Var2.n = (byte) 2;
        ei0Var2.w();
    }
}
