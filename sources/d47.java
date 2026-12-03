// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class d47 implements x37, pt3 {
    public final f47 a;
    public final /* synthetic */ g47 b;

    public d47(g47 g47Var, f47 f47Var) {
        this.b = g47Var;
        this.a = f47Var;
    }

    @Override // pt3
    public final void I(int i, t37 t37Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new c47(this, a, (byte) 0));
        }
    }

    @Override // pt3
    public final void N(int i, t37 t37Var, hl2 hl2Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new kl6((Object) this, (Object) a, (Object) hl2Var, (byte) 12));
        }
    }

    @Override // x37
    public final void O(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var, int i2) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new ob7((Object) this, (Object) a, (Object) ke6Var, (Object) hx6Var, i2, (byte) 22));
        }
    }

    public final Pair a(int i, t37 t37Var) {
        t37 t37Var2;
        f47 f47Var = this.a;
        t37 t37Var3 = null;
        if (t37Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= f47Var.c.size()) {
                    t37Var2 = null;
                    break;
                }
                if (((t37) f47Var.c.get(i2)).d == t37Var.d) {
                    Object obj = t37Var.a;
                    Object obj2 = f47Var.b;
                    int i3 = xl8.n;
                    t37Var2 = t37Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (t37Var2 == null) {
                return null;
            }
            t37Var3 = t37Var2;
        }
        return Pair.create(Integer.valueOf(i + f47Var.d), t37Var3);
    }

    @Override // pt3
    public final void h(int i, t37 t37Var, Exception exc) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new kl6((Object) this, (Object) a, (Object) exc, (byte) 13));
        }
    }

    @Override // x37
    public final void j(int i, t37 t37Var, hx6 hx6Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new a47(this, a, hx6Var, (byte) 1));
        }
    }

    @Override // x37
    public final void k(int i, t37 t37Var, hx6 hx6Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new a47(this, a, hx6Var, (byte) 0));
        }
    }

    @Override // pt3
    public final void n(int i, t37 t37Var, int i2) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new le4((Object) this, (Object) a, i2, (byte) 9));
        }
    }

    @Override // x37
    public final void s(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new b47(this, a, ke6Var, hx6Var, (byte) 0));
        }
    }

    @Override // x37
    public final void u(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new b47(this, a, ke6Var, hx6Var, (byte) 1));
        }
    }

    @Override // x37
    public final void w(int i, t37 t37Var, ke6 ke6Var, hx6 hx6Var, IOException iOException, boolean z) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new jca((Object) this, (Object) a, (Object) ke6Var, (Object) hx6Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // pt3
    public final void y(int i, t37 t37Var) {
        Pair a = a(i, t37Var);
        if (a != null) {
            this.b.j.e(new c47(this, a, (byte) 1));
        }
    }
}
