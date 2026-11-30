// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ge9 {
    public final vg0 a;
    public final int b;
    public final vg0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public ge9(vg0 vg0Var, vg0 vg0Var2, int i) {
        this.a = vg0Var;
        this.b = i;
        this.c = vg0Var2;
    }

    public static void b(vg0 vg0Var) {
        byte b = vg0Var.n;
        if (b == 2) {
            u0f.p(b == 2);
            vg0Var.n = (byte) 1;
            vg0Var.x();
        }
    }

    public static boolean k(vg0 vg0Var) {
        return vg0Var.n != 0;
    }

    public static void o(vg0 vg0Var, long j) {
        vg0Var.E = true;
        if (vg0Var instanceof tpb) {
            tpb tpbVar = (tpb) vg0Var;
            u0f.p(tpbVar.E);
            tpbVar.c0 = j;
        }
    }

    public final void a(vg0 vg0Var, rc3 rc3Var) {
        u0f.p(this.a == vg0Var || this.c == vg0Var);
        if (k(vg0Var)) {
            if (vg0Var == ((vg0) rc3Var.e)) {
                rc3Var.f = null;
                rc3Var.e = null;
                rc3Var.a = true;
            }
            b(vg0Var);
            u0f.p(vg0Var.n == 1);
            vg0Var.c.s();
            vg0Var.n = (byte) 0;
            vg0Var.r = null;
            vg0Var.s = null;
            vg0Var.E = false;
            vg0Var.q();
            vg0Var.H = null;
            vg0Var.I = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        vg0 vg0Var = this.c;
        return (k ? 1 : 0) + ((vg0Var == null || !k(vg0Var)) ? 0 : 1);
    }

    public final vg0 d(fw6 fw6Var) {
        rw9 rw9Var;
        if (fw6Var == null || (rw9Var = fw6Var.c[this.b]) == null) {
            return null;
        }
        vg0 vg0Var = this.a;
        if (vg0Var.r == rw9Var) {
            return vg0Var;
        }
        vg0 vg0Var2 = this.c;
        if (vg0Var2 == null || vg0Var2.r != rw9Var) {
            return null;
        }
        return vg0Var2;
    }

    public final boolean e(fw6 fw6Var, vg0 vg0Var) {
        if (vg0Var == null) {
            return true;
        }
        rw9[] rw9VarArr = fw6Var.c;
        int i = this.b;
        rw9 rw9Var = rw9VarArr[i];
        rw9 rw9Var2 = vg0Var.r;
        if (rw9Var2 == null) {
            return true;
        }
        if (rw9Var2 == rw9Var) {
            if (rw9Var == null || vg0Var.m()) {
                return true;
            }
            fw6 fw6Var2 = fw6Var.m;
            if (fw6Var.g.f && fw6Var2 != null && fw6Var2.e && ((vg0Var instanceof tpb) || (vg0Var instanceof ki7) || vg0Var.y >= fw6Var2.e())) {
                return true;
            }
        }
        do {
            fw6Var = fw6Var.m;
            if (fw6Var == null) {
                return false;
            }
        } while (!Objects.equals(fw6Var.c[i], vg0Var.r));
        return true;
    }

    public final boolean f() {
        vg0 vg0Var = this.a;
        boolean n = k(vg0Var) ? vg0Var.n() : true;
        vg0 vg0Var2 = this.c;
        return (vg0Var2 == null || vg0Var2.n == 0) ? n : n & vg0Var2.n();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(fw6 fw6Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(fw6Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(fw6Var) == this.c);
    }

    public final boolean i(fw6 fw6Var) {
        return d(fw6Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        vg0 vg0Var = this.c;
        vg0Var.getClass();
        return vg0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                vg0 vg0Var = this.a;
                u0f.p(vg0Var.n == 0);
                vg0Var.c.s();
                vg0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            vg0 vg0Var2 = this.c;
            vg0Var2.getClass();
            u0f.p(vg0Var2.n == 0);
            vg0Var2.c.s();
            vg0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(vg0 vg0Var, fw6 fw6Var, b6c b6cVar, rc3 rc3Var) {
        vg0 vg0Var2;
        byte b;
        byte b2;
        rw9[] rw9VarArr = fw6Var.c;
        if (vg0Var == null || vg0Var.n == 0 || (vg0Var == (vg0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (vg0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        rw9 rw9Var = vg0Var.r;
        int i = this.b;
        Object[] objArr = rw9Var != rw9VarArr[i];
        boolean q = b6cVar.q(i);
        if (!q || objArr != false) {
            if (!vg0Var.E) {
                p74 p74Var = ((p74[]) b6cVar.d)[i];
                int length = p74Var != null ? p74Var.length() : 0;
                np4[] np4VarArr = new np4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    p74Var.getClass();
                    np4VarArr[i2] = p74Var.i(i2);
                }
                rw9 rw9Var2 = rw9VarArr[i];
                rw9Var2.getClass();
                vg0Var.C(np4VarArr, rw9Var2, fw6Var.e(), fw6Var.p, fw6Var.g.a);
                return 3;
            }
            if (!vg0Var.n()) {
                return 0;
            }
            a(vg0Var, rc3Var);
            if (!q || g()) {
                l(vg0Var == vg0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        vg0 vg0Var = this.c;
        if (vg0Var == null || vg0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        vg0 vg0Var = this.a;
        byte b2 = vg0Var.n;
        if (b2 == 1 && this.d != 5) {
            u0f.p(b2 == 1);
            vg0Var.n = (byte) 2;
            vg0Var.w();
            return;
        }
        vg0 vg0Var2 = this.c;
        if (vg0Var2 == null || (b = vg0Var2.n) != 1 || this.d == 4) {
            return;
        }
        u0f.p(b == 1);
        vg0Var2.n = (byte) 2;
        vg0Var2.w();
    }
}
