// default package

import j$.util.Objects;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ok9 {
    public final ui0 a;
    public final int b;
    public final ui0 c;
    public byte d = 0;
    public boolean e = false;
    public boolean f = false;

    public ok9(ui0 ui0Var, ui0 ui0Var2, int i) {
        this.a = ui0Var;
        this.b = i;
        this.c = ui0Var2;
    }

    public static void b(ui0 ui0Var) {
        byte b = ui0Var.n;
        if (b == 2) {
            wyh.q(b == 2);
            ui0Var.n = (byte) 1;
            ui0Var.x();
        }
    }

    public static boolean k(ui0 ui0Var) {
        return ui0Var.n != 0;
    }

    public static void o(ui0 ui0Var, long j) {
        ui0Var.H = true;
        if (ui0Var instanceof tje) {
            tje tjeVar = (tje) ui0Var;
            wyh.q(tjeVar.H);
            tjeVar.f0 = j;
        }
    }

    public final void a(ui0 ui0Var, xe3 xe3Var) {
        wyh.q(this.a == ui0Var || this.c == ui0Var);
        if (k(ui0Var)) {
            if (ui0Var == ((ui0) xe3Var.e)) {
                xe3Var.f = null;
                xe3Var.e = null;
                xe3Var.a = true;
            }
            b(ui0Var);
            wyh.q(ui0Var.n == 1);
            ui0Var.c.b();
            ui0Var.n = (byte) 0;
            ui0Var.r = null;
            ui0Var.s = null;
            ui0Var.H = false;
            ui0Var.p();
            ui0Var.K = null;
            ui0Var.L = -9223372036854775807L;
        }
    }

    public final int c() {
        boolean k = k(this.a);
        ui0 ui0Var = this.c;
        return (k ? 1 : 0) + ((ui0Var == null || !k(ui0Var)) ? 0 : 1);
    }

    public final ui0 d(n17 n17Var) {
        y2a y2aVar;
        if (n17Var == null || (y2aVar = n17Var.c[this.b]) == null) {
            return null;
        }
        ui0 ui0Var = this.a;
        if (ui0Var.r == y2aVar) {
            return ui0Var;
        }
        ui0 ui0Var2 = this.c;
        if (ui0Var2 == null || ui0Var2.r != y2aVar) {
            return null;
        }
        return ui0Var2;
    }

    public final boolean e(n17 n17Var, ui0 ui0Var) {
        if (ui0Var == null) {
            return true;
        }
        y2a[] y2aVarArr = n17Var.c;
        int i = this.b;
        y2a y2aVar = y2aVarArr[i];
        y2a y2aVar2 = ui0Var.r;
        if (y2aVar2 == null) {
            return true;
        }
        if (y2aVar2 == y2aVar) {
            if (y2aVar == null || ui0Var.k()) {
                return true;
            }
            n17 n17Var2 = n17Var.m;
            if (n17Var.g.f && n17Var2 != null && n17Var2.e && ((ui0Var instanceof tje) || (ui0Var instanceof tn7) || ui0Var.y >= n17Var2.e())) {
                return true;
            }
        }
        do {
            n17Var = n17Var.m;
            if (n17Var == null) {
                return false;
            }
        } while (!Objects.equals(n17Var.c[i], ui0Var.r));
        return true;
    }

    public final boolean f() {
        ui0 ui0Var = this.a;
        boolean l = k(ui0Var) ? ui0Var.l() : true;
        ui0 ui0Var2 = this.c;
        return (ui0Var2 == null || ui0Var2.n == 0) ? l : l & ui0Var2.l();
    }

    public final boolean g() {
        byte b = this.d;
        return b == 2 || b == 5 || b == 3 || b == 4;
    }

    public final boolean h(n17 n17Var) {
        byte b = this.d;
        boolean z = (b == 2 || b == 5) && d(n17Var) == this.a;
        byte b2 = this.d;
        return z || ((b2 == 3 || b2 == 4) && d(n17Var) == this.c);
    }

    public final boolean i(n17 n17Var) {
        return d(n17Var) != null;
    }

    public final boolean j() {
        byte b = this.d;
        if (b == 0 || b == 2 || b == 5) {
            return k(this.a);
        }
        ui0 ui0Var = this.c;
        ui0Var.getClass();
        return ui0Var.n != 0;
    }

    public final void l(boolean z) {
        if (z) {
            if (this.e) {
                ui0 ui0Var = this.a;
                wyh.q(ui0Var.n == 0);
                ui0Var.c.b();
                ui0Var.v();
                this.e = false;
                return;
            }
            return;
        }
        if (this.f) {
            ui0 ui0Var2 = this.c;
            ui0Var2.getClass();
            wyh.q(ui0Var2.n == 0);
            ui0Var2.c.b();
            ui0Var2.v();
            this.f = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(ui0 ui0Var, n17 n17Var, fs6 fs6Var, xe3 xe3Var) {
        ui0 ui0Var2;
        byte b;
        byte b2;
        y2a[] y2aVarArr = n17Var.c;
        if (ui0Var == null || ui0Var.n == 0 || (ui0Var == (ui0Var2 = this.a) && ((b2 = this.d) == 2 || b2 == 5))) {
            return 1;
        }
        if (ui0Var == this.c && ((b = this.d) == 3 || b == 4)) {
            return 1;
        }
        y2a y2aVar = ui0Var.r;
        int i = this.b;
        Object[] objArr = y2aVar != y2aVarArr[i];
        boolean s = fs6Var.s(i);
        if (!s || objArr != false) {
            if (!ui0Var.H) {
                sa4 sa4Var = ((sa4[]) fs6Var.d)[i];
                int length = sa4Var != null ? sa4Var.length() : 0;
                et4[] et4VarArr = new et4[length];
                for (int i2 = 0; i2 < length; i2++) {
                    sa4Var.getClass();
                    et4VarArr[i2] = sa4Var.i(i2);
                }
                y2a y2aVar2 = y2aVarArr[i];
                y2aVar2.getClass();
                ui0Var.C(et4VarArr, y2aVar2, n17Var.e(), n17Var.p, n17Var.g.a);
                return 3;
            }
            if (!ui0Var.l()) {
                return 0;
            }
            a(ui0Var, xe3Var);
            if (!s || g()) {
                l(ui0Var == ui0Var2);
                return 1;
            }
        }
        return 1;
    }

    public final void n() {
        if (!k(this.a)) {
            l(true);
        }
        ui0 ui0Var = this.c;
        if (ui0Var == null || ui0Var.n != 0) {
            return;
        }
        l(false);
    }

    public final void p() {
        byte b;
        ui0 ui0Var = this.a;
        byte b2 = ui0Var.n;
        if (b2 == 1 && this.d != 5) {
            wyh.q(b2 == 1);
            ui0Var.n = (byte) 2;
            ui0Var.w();
            return;
        }
        ui0 ui0Var2 = this.c;
        if (ui0Var2 == null || (b = ui0Var2.n) != 1 || this.d == 4) {
            return;
        }
        wyh.q(b == 1);
        ui0Var2.n = (byte) 2;
        ui0Var2.w();
    }
}
