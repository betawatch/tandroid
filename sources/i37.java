// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class i37 implements c37, us3 {
    public final k37 a;
    public final /* synthetic */ l37 b;

    public i37(l37 l37Var, k37 k37Var) {
        this.b = l37Var;
        this.a = k37Var;
    }

    @Override // us3
    public final void I(int i, y27 y27Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new h37(this, a, (byte) 0));
        }
    }

    @Override // us3
    public final void N(int i, y27 y27Var, tk2 tk2Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new ok6((Object) this, (Object) a, (Object) tk2Var, (byte) 12));
        }
    }

    @Override // c37
    public final void O(int i, y27 y27Var, od6 od6Var, mw6 mw6Var, int i2) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new va7((Object) this, (Object) a, (Object) od6Var, (Object) mw6Var, i2, (byte) 22));
        }
    }

    public final Pair a(int i, y27 y27Var) {
        y27 y27Var2;
        k37 k37Var = this.a;
        y27 y27Var3 = null;
        if (y27Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= k37Var.c.size()) {
                    y27Var2 = null;
                    break;
                }
                if (((y27) k37Var.c.get(i2)).d == y27Var.d) {
                    Object obj = y27Var.a;
                    Object obj2 = k37Var.b;
                    int i3 = hl8.n;
                    y27Var2 = y27Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (y27Var2 == null) {
                return null;
            }
            y27Var3 = y27Var2;
        }
        return Pair.create(Integer.valueOf(i + k37Var.d), y27Var3);
    }

    @Override // us3
    public final void h(int i, y27 y27Var, Exception exc) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new ok6((Object) this, (Object) a, (Object) exc, (byte) 13));
        }
    }

    @Override // c37
    public final void j(int i, y27 y27Var, mw6 mw6Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new f37(this, a, mw6Var, (byte) 1));
        }
    }

    @Override // c37
    public final void k(int i, y27 y27Var, mw6 mw6Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new f37(this, a, mw6Var, (byte) 0));
        }
    }

    @Override // us3
    public final void n(int i, y27 y27Var, int i2) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new pd4((Object) this, (Object) a, i2, (byte) 9));
        }
    }

    @Override // c37
    public final void s(int i, y27 y27Var, od6 od6Var, mw6 mw6Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new g37(this, a, od6Var, mw6Var, (byte) 0));
        }
    }

    @Override // c37
    public final void u(int i, y27 y27Var, od6 od6Var, mw6 mw6Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new g37(this, a, od6Var, mw6Var, (byte) 1));
        }
    }

    @Override // c37
    public final void w(int i, y27 y27Var, od6 od6Var, mw6 mw6Var, IOException iOException, boolean z) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new uba((Object) this, (Object) a, (Object) od6Var, (Object) mw6Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // us3
    public final void y(int i, y27 y27Var) {
        Pair a = a(i, y27Var);
        if (a != null) {
            this.b.j.e(new h37(this, a, (byte) 1));
        }
    }
}
