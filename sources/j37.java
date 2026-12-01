// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class j37 implements d37, vs3 {
    public final l37 a;
    public final /* synthetic */ m37 b;

    public j37(m37 m37Var, l37 l37Var) {
        this.b = m37Var;
        this.a = l37Var;
    }

    @Override // vs3
    public final void I(int i, z27 z27Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new i37(this, a, (byte) 0));
        }
    }

    @Override // vs3
    public final void N(int i, z27 z27Var, tk2 tk2Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new pk6((Object) this, (Object) a, (Object) tk2Var, (byte) 12));
        }
    }

    @Override // d37
    public final void O(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var, int i2) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new va7((Object) this, (Object) a, (Object) pd6Var, (Object) nw6Var, i2, (byte) 22));
        }
    }

    public final Pair a(int i, z27 z27Var) {
        z27 z27Var2;
        l37 l37Var = this.a;
        z27 z27Var3 = null;
        if (z27Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= l37Var.c.size()) {
                    z27Var2 = null;
                    break;
                }
                if (((z27) l37Var.c.get(i2)).d == z27Var.d) {
                    Object obj = z27Var.a;
                    Object obj2 = l37Var.b;
                    int i3 = gl8.n;
                    z27Var2 = z27Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (z27Var2 == null) {
                return null;
            }
            z27Var3 = z27Var2;
        }
        return Pair.create(Integer.valueOf(i + l37Var.d), z27Var3);
    }

    @Override // vs3
    public final void h(int i, z27 z27Var, Exception exc) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new pk6((Object) this, (Object) a, (Object) exc, (byte) 13));
        }
    }

    @Override // d37
    public final void j(int i, z27 z27Var, nw6 nw6Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new g37(this, a, nw6Var, (byte) 1));
        }
    }

    @Override // d37
    public final void k(int i, z27 z27Var, nw6 nw6Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new g37(this, a, nw6Var, (byte) 0));
        }
    }

    @Override // vs3
    public final void n(int i, z27 z27Var, int i2) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new qd4((Object) this, (Object) a, i2, (byte) 9));
        }
    }

    @Override // d37
    public final void s(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new h37(this, a, pd6Var, nw6Var, (byte) 0));
        }
    }

    @Override // d37
    public final void u(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new h37(this, a, pd6Var, nw6Var, (byte) 1));
        }
    }

    @Override // d37
    public final void w(int i, z27 z27Var, pd6 pd6Var, nw6 nw6Var, IOException iOException, boolean z) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new tba((Object) this, (Object) a, (Object) pd6Var, (Object) nw6Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // vs3
    public final void y(int i, z27 z27Var) {
        Pair a = a(i, z27Var);
        if (a != null) {
            this.b.j.e(new i37(this, a, (byte) 1));
        }
    }
}
