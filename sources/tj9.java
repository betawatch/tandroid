// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tj9 {
    public final ei0 a;
    public final int b;
    public final ei0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public tj9(ei0 ei0Var, ei0 ei0Var2, int i) {
        this.a = ei0Var;
        this.b = i;
        this.c = ei0Var2;
    }

    public static void b(ei0 ei0Var) {
        byte b = ei0Var.n;
        if (b == 2) {
            o7f.p(b == 2);
            ei0Var.n = (byte) 1;
            ei0Var.x();
        }
    }

    public static boolean k(ei0 ei0Var) {
        return ei0Var.n != 0;
    }

    public static void o(ei0 ei0Var, long j) {
        ei0Var.E = true;
        if (ei0Var instanceof ewb) {
            ewb ewbVar = (ewb) ei0Var;
            o7f.p(ewbVar.E);
            ewbVar.c0 = j;
        }
    }

    public final void a(ei0 ei0Var, bf3 bf3Var) {
        o7f.p(this.a == ei0Var || this.c == ei0Var);
        if (k(ei0Var)) {
            if (ei0Var == ((ei0) bf3Var.e)) {
                bf3Var.f = null;
                bf3Var.e = null;
                bf3Var.a = true;
            }
            b(ei0Var);
            o7f.p(ei0Var.n == 1);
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

    public final ei0 d(g07 g07Var) {
        a2a a2aVar;
        if (g07Var == null || (a2aVar = g07Var.c[this.b]) == null) {
            return null;
        }
        ei0 ei0Var = this.a;
        if (ei0Var.r == a2aVar) {
            return ei0Var;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 == null || ei0Var2.r != a2aVar) {
            return null;
        }
        return ei0Var2;
    }

    public final boolean e(g07 g07Var, ei0 ei0Var) {
        if (ei0Var == null) {
            return true;
        }
        a2a[] a2aVarArr = g07Var.c;
        int i = this.b;
        a2a a2aVar = a2aVarArr[i];
        a2a a2aVar2 = ei0Var.r;
        if (a2aVar2 == null) {
            return true;
        }
        if (a2aVar2 == a2aVar) {
            if (a2aVar == null || ei0Var.m()) {
                return true;
            }
            g07 g07Var2 = g07Var.m;
            if (g07Var.g.f && g07Var2 != null && g07Var2.e && ((ei0Var instanceof ewb) || (ei0Var instanceof sm7) || ei0Var.y >= g07Var2.e())) {
                return true;
            }
        }
        do {
            g07Var = g07Var.m;
            if (g07Var == null) {
                return false;
            }
        } while (!Objects.equals(g07Var.c[i], ei0Var.r));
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

    public final boolean h(g07 g07Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(g07Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(g07Var) == this.c);
    }

    public final boolean i(g07 g07Var) {
        return d(g07Var) != null;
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
                o7f.p(ei0Var.n == 0);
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
            o7f.p(ei0Var2.n == 0);
            ei0Var2.c.h();
            ei0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(ei0 ei0Var, g07 g07Var, ncc nccVar, bf3 bf3Var) {
        ei0 ei0Var2;
        byte b;
        byte b2;
        a2a[] a2aVarArr = g07Var.c;
        if (ei0Var == null || ei0Var.n == 0 || (ei0Var == (ei0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (ei0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        a2a a2aVar = ei0Var.r;
        int i = this.b;
        Object[] objArr = a2aVar != a2aVarArr[i];
        boolean q = nccVar.q(i);
        if (!q || objArr != false) {
            if (!ei0Var.E) {
                da4 da4Var = ((da4[]) nccVar.d)[i];
                int length = da4Var != null ? da4Var.length() : 0;
                is4[] is4VarArr = new is4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    da4Var.getClass();
                    is4VarArr[i2] = da4Var.i(i2);
                }
                a2a a2aVar2 = a2aVarArr[i];
                a2aVar2.getClass();
                ei0Var.C(is4VarArr, a2aVar2, g07Var.e(), g07Var.p, g07Var.g.a);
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
            o7f.p(b2 == 1);
            ei0Var.n = (byte) 2;
            ei0Var.w();
            return;
        }
        ei0 ei0Var2 = this.c;
        if (ei0Var2 == null || (b = ei0Var2.n) != 1 || this.d == 4) {
            return;
        }
        o7f.p(b == 1);
        ei0Var2.n = (byte) 2;
        ei0Var2.w();
    }
}
