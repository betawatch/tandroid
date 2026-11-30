// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class j17 implements d17, xr3 {
    public final l17 a;
    public final /* synthetic */ m17 b;

    public j17(m17 m17Var, l17 l17Var) {
        this.b = m17Var;
        this.a = l17Var;
    }

    @Override // xr3
    public final void I(int i, z07 z07Var) {
        Pair a = a(i, z07Var);
        if (a != null) {
            this.b.j.e(new i17(this, a, (byte) 0));
        }
    }

    @Override // xr3
    public final void N(int i, z07 z07Var, zj2 zj2Var) {
        Pair a = a(i, z07Var);
        if (a != null) {
            this.b.j.e(new di6(this, a, zj2Var, (byte) 13));
        }
    }

    @Override // d17
    public final void O(int i, z07 z07Var, nb6 nb6Var, nu6 nu6Var, int i2) {
        Pair a = a(i, z07Var);
        if (a != null) {
            this.b.j.e(new s87((Object) this, (Object) a, (Object) nb6Var, (Object) nu6Var, i2, (byte) 21));
        }
    }

    public final Pair a(int i, z07 z07Var) {
        z07 z07Var2;
        l17 l17Var = this.a;
        z07 z07Var3 = null;
        if (z07Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= l17Var.c.size()) {
                    z07Var2 = null;
                    break;
                }
                if (((z07) l17Var.c.get(i2)).d == z07Var.d) {
                    Object obj = z07Var.a;
                    Object obj2 = l17Var.b;
                    int i3 = ti8.n;
                    z07Var2 = z07Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (z07Var2 == null) {
                return null;
            }
            z07Var3 = z07Var2;
        }
        return Pair.create(Integer.valueOf(i + l17Var.d), z07Var3);
    }

    @Override // xr3
    public final void i(int i, z07 z07Var, Exception exc) {
        Pair a = a(i, z07Var);
        if (a != null) {
            this.b.j.e(new di6(this, a, exc, (byte) 14));
        }
    }

    @Override // d17
    public final void j(int i, z07 z07Var, nu6 nu6Var) {
        Pair a = a(i, z07Var);
        if (a != null) {
            this.b.j.e(new g17(this, a, nu6Var, (byte) 1));
        }
    }

    @Override // d17
    public final void k(int i, z07 z07Var, nu6 nu6Var) {
        Pair a = a(i, z07Var);
        if (a != null) {
            this.b.j.e(new g17(this, a, nu6Var, (byte) 0));
        }
    }

    @Override // xr3
    public final void n(int i, z07 z07Var, int i2) {
        Pair a = a(i, z07Var);
        if (a != null) {
            this.b.j.e(new oc4((Object) this, (Object) a, i2, (byte) 9));
        }
    }

    @Override // d17
    public final void s(int i, z07 z07Var, nb6 nb6Var, nu6 nu6Var) {
        Pair a = a(i, z07Var);
        if (a != null) {
            this.b.j.e(new h17(this, a, nb6Var, nu6Var, (byte) 0));
        }
    }

    @Override // d17
    public final void u(int i, z07 z07Var, nb6 nb6Var, nu6 nu6Var) {
        Pair a = a(i, z07Var);
        if (a != null) {
            this.b.j.e(new h17(this, a, nb6Var, nu6Var, (byte) 1));
        }
    }

    @Override // d17
    public final void w(int i, z07 z07Var, nb6 nb6Var, nu6 nu6Var, IOException iOException, boolean z) {
        Pair a = a(i, z07Var);
        if (a != null) {
            this.b.j.e(new k9a((Object) this, (Object) a, (Object) nb6Var, (Object) nu6Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // xr3
    public final void y(int i, z07 z07Var) {
        Pair a = a(i, z07Var);
        if (a != null) {
            this.b.j.e(new i17(this, a, (byte) 1));
        }
    }
}
