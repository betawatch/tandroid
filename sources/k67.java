// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class k67 implements e67, nu3 {
    public final m67 a;
    public final /* synthetic */ n67 b;

    public k67(n67 n67Var, m67 m67Var) {
        this.b = n67Var;
        this.a = m67Var;
    }

    @Override // nu3
    public final void I(int i, a67 a67Var) {
        Pair b = b(i, a67Var);
        if (b != null) {
            this.b.j.e(new j67(this, b, (byte) 0));
        }
    }

    @Override // nu3
    public final void N(int i, a67 a67Var, bm2 bm2Var) {
        Pair b = b(i, a67Var);
        if (b != null) {
            this.b.j.e(new un6((Object) this, (Object) b, (Object) bm2Var, (byte) 14));
        }
    }

    @Override // e67
    public final void O(int i, a67 a67Var, ch6 ch6Var, pz6 pz6Var, int i2) {
        Pair b = b(i, a67Var);
        if (b != null) {
            this.b.j.e(new be7((Object) this, (Object) b, (Object) ch6Var, (Object) pz6Var, i2, (byte) 22));
        }
    }

    @Override // nu3
    public final void a(int i, a67 a67Var, Exception exc) {
        Pair b = b(i, a67Var);
        if (b != null) {
            this.b.j.e(new un6((Object) this, (Object) b, (Object) exc, (byte) 15));
        }
    }

    public final Pair b(int i, a67 a67Var) {
        a67 a67Var2;
        m67 m67Var = this.a;
        a67 a67Var3 = null;
        if (a67Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= m67Var.c.size()) {
                    a67Var2 = null;
                    break;
                }
                if (((a67) m67Var.c.get(i2)).d == a67Var.d) {
                    Object obj = a67Var.a;
                    Object obj2 = m67Var.b;
                    int i3 = mp8.n;
                    a67Var2 = a67Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (a67Var2 == null) {
                return null;
            }
            a67Var3 = a67Var2;
        }
        return Pair.create(Integer.valueOf(i + m67Var.d), a67Var3);
    }

    @Override // e67
    public final void i(int i, a67 a67Var, pz6 pz6Var) {
        Pair b = b(i, a67Var);
        if (b != null) {
            this.b.j.e(new h67(this, b, pz6Var, (byte) 1));
        }
    }

    @Override // e67
    public final void k(int i, a67 a67Var, pz6 pz6Var) {
        Pair b = b(i, a67Var);
        if (b != null) {
            this.b.j.e(new h67(this, b, pz6Var, (byte) 0));
        }
    }

    @Override // nu3
    public final void n(int i, a67 a67Var, int i2) {
        Pair b = b(i, a67Var);
        if (b != null) {
            this.b.j.e(new sf4((Object) this, (Object) b, i2, (byte) 9));
        }
    }

    @Override // e67
    public final void s(int i, a67 a67Var, ch6 ch6Var, pz6 pz6Var) {
        Pair b = b(i, a67Var);
        if (b != null) {
            this.b.j.e(new i67(this, b, ch6Var, pz6Var, (byte) 0));
        }
    }

    @Override // e67
    public final void u(int i, a67 a67Var, ch6 ch6Var, pz6 pz6Var) {
        Pair b = b(i, a67Var);
        if (b != null) {
            this.b.j.e(new i67(this, b, ch6Var, pz6Var, (byte) 1));
        }
    }

    @Override // e67
    public final void w(int i, a67 a67Var, ch6 ch6Var, pz6 pz6Var, IOException iOException, boolean z) {
        Pair b = b(i, a67Var);
        if (b != null) {
            this.b.j.e(new yfa((Object) this, (Object) b, (Object) ch6Var, (Object) pz6Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // nu3
    public final void y(int i, a67 a67Var) {
        Pair b = b(i, a67Var);
        if (b != null) {
            this.b.j.e(new j67(this, b, (byte) 1));
        }
    }
}
