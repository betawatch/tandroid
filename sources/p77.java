// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class p77 implements j77, ou3 {
    public final r77 a;
    public final /* synthetic */ s77 b;

    public p77(s77 s77Var, r77 r77Var) {
        this.b = s77Var;
        this.a = r77Var;
    }

    @Override // ou3
    public final void I(int i, f77 f77Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new o77(this, b, (byte) 0));
        }
    }

    @Override // ou3
    public final void N(int i, f77 f77Var, bm2 bm2Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new vn6(this, b, bm2Var, (byte) 17));
        }
    }

    @Override // j77
    public final void O(int i, f77 f77Var, qh6 qh6Var, t07 t07Var, int i2) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new ef7((Object) this, (Object) b, (Object) qh6Var, (Object) t07Var, i2, (byte) 22));
        }
    }

    @Override // ou3
    public final void a(int i, f77 f77Var, Exception exc) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new vn6(this, b, exc, (byte) 18));
        }
    }

    public final Pair b(int i, f77 f77Var) {
        f77 f77Var2;
        r77 r77Var = this.a;
        f77 f77Var3 = null;
        if (f77Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= r77Var.c.size()) {
                    f77Var2 = null;
                    break;
                }
                if (((f77) r77Var.c.get(i2)).d == f77Var.d) {
                    Object obj = f77Var.a;
                    Object obj2 = r77Var.b;
                    int i3 = er8.n;
                    f77Var2 = f77Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (f77Var2 == null) {
                return null;
            }
            f77Var3 = f77Var2;
        }
        return Pair.create(Integer.valueOf(i + r77Var.d), f77Var3);
    }

    @Override // j77
    public final void j(int i, f77 f77Var, t07 t07Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new m77(this, b, t07Var, (byte) 1));
        }
    }

    @Override // j77
    public final void k(int i, f77 f77Var, t07 t07Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new m77(this, b, t07Var, (byte) 0));
        }
    }

    @Override // ou3
    public final void n(int i, f77 f77Var, int i2) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new pf4((Object) this, (Object) b, i2, (byte) 9));
        }
    }

    @Override // j77
    public final void s(int i, f77 f77Var, qh6 qh6Var, t07 t07Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new n77(this, b, qh6Var, t07Var, (byte) 0));
        }
    }

    @Override // j77
    public final void u(int i, f77 f77Var, qh6 qh6Var, t07 t07Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new n77(this, b, qh6Var, t07Var, (byte) 1));
        }
    }

    @Override // j77
    public final void w(int i, f77 f77Var, qh6 qh6Var, t07 t07Var, IOException iOException, boolean z) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new kha((Object) this, (Object) b, (Object) qh6Var, (Object) t07Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // ou3
    public final void y(int i, f77 f77Var) {
        Pair b = b(i, f77Var);
        if (b != null) {
            this.b.j.e(new o77(this, b, (byte) 1));
        }
    }
}
