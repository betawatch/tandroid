// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u37 implements o37, nt3 {
    public final w37 a;
    public final /* synthetic */ x37 b;

    public u37(x37 x37Var, w37 w37Var) {
        this.b = x37Var;
        this.a = w37Var;
    }

    @Override // nt3
    public final void H(int i, k37 k37Var, ojh ojhVar) {
        Pair d = d(i, k37Var);
        if (d != null) {
            this.b.j.f(new dk6(this, d, ojhVar, (byte) 19));
        }
    }

    @Override // nt3
    public final void J(int i, k37 k37Var) {
        Pair d = d(i, k37Var);
        if (d != null) {
            this.b.j.f(new t37(this, d, (byte) 0));
        }
    }

    @Override // o37
    public final void O(int i, k37 k37Var, ud6 ud6Var, ax6 ax6Var, int i2) {
        Pair d = d(i, k37Var);
        if (d != null) {
            this.b.j.f(new ua7((Object) this, (Object) d, (Object) ud6Var, (Object) ax6Var, i2, (byte) 22));
        }
    }

    @Override // nt3
    public final void a(int i, k37 k37Var, Exception exc) {
        Pair d = d(i, k37Var);
        if (d != null) {
            this.b.j.f(new dk6(this, d, exc, (byte) 20));
        }
    }

    @Override // o37
    public final void b(int i, k37 k37Var, ax6 ax6Var) {
        Pair d = d(i, k37Var);
        if (d != null) {
            this.b.j.f(new r37(this, d, ax6Var, (byte) 1));
        }
    }

    @Override // o37
    public final void c(int i, k37 k37Var, ax6 ax6Var) {
        Pair d = d(i, k37Var);
        if (d != null) {
            this.b.j.f(new r37(this, d, ax6Var, (byte) 0));
        }
    }

    public final Pair d(int i, k37 k37Var) {
        k37 k37Var2;
        w37 w37Var = this.a;
        k37 k37Var3 = null;
        if (k37Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= w37Var.c.size()) {
                    k37Var2 = null;
                    break;
                }
                if (((k37) w37Var.c.get(i2)).d == k37Var.d) {
                    Object obj = k37Var.a;
                    Object obj2 = w37Var.b;
                    int i3 = bm8.n;
                    k37Var2 = k37Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (k37Var2 == null) {
                return null;
            }
            k37Var3 = k37Var2;
        }
        return Pair.create(Integer.valueOf(i + w37Var.d), k37Var3);
    }

    @Override // nt3
    public final void n(int i, k37 k37Var, int i2) {
        Pair d = d(i, k37Var);
        if (d != null) {
            this.b.j.f(new he4((Object) this, (Object) d, i2, (byte) 9));
        }
    }

    @Override // o37
    public final void s(int i, k37 k37Var, ud6 ud6Var, ax6 ax6Var) {
        Pair d = d(i, k37Var);
        if (d != null) {
            this.b.j.f(new s37(this, d, ud6Var, ax6Var, (byte) 0));
        }
    }

    @Override // o37
    public final void u(int i, k37 k37Var, ud6 ud6Var, ax6 ax6Var) {
        Pair d = d(i, k37Var);
        if (d != null) {
            this.b.j.f(new s37(this, d, ud6Var, ax6Var, (byte) 1));
        }
    }

    @Override // o37
    public final void w(int i, k37 k37Var, ud6 ud6Var, ax6 ax6Var, IOException iOException, boolean z) {
        Pair d = d(i, k37Var);
        if (d != null) {
            this.b.j.f(new oaa((Object) this, (Object) d, (Object) ud6Var, (Object) ax6Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // nt3
    public final void y(int i, k37 k37Var) {
        Pair d = d(i, k37Var);
        if (d != null) {
            this.b.j.f(new t37(this, d, (byte) 1));
        }
    }
}
