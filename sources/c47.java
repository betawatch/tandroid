// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class c47 implements w37, ot3 {
    public final e47 a;
    public final /* synthetic */ f47 b;

    public c47(f47 f47Var, e47 e47Var) {
        this.b = f47Var;
        this.a = e47Var;
    }

    @Override // ot3
    public final void I(int i, s37 s37Var) {
        Pair a = a(i, s37Var);
        if (a != null) {
            this.b.j.e(new b47(this, a, (byte) 0));
        }
    }

    @Override // ot3
    public final void N(int i, s37 s37Var, gl2 gl2Var) {
        Pair a = a(i, s37Var);
        if (a != null) {
            this.b.j.e(new jl6((Object) this, (Object) a, (Object) gl2Var, (byte) 12));
        }
    }

    @Override // w37
    public final void O(int i, s37 s37Var, je6 je6Var, gx6 gx6Var, int i2) {
        Pair a = a(i, s37Var);
        if (a != null) {
            this.b.j.e(new ob7((Object) this, (Object) a, (Object) je6Var, (Object) gx6Var, i2, (byte) 22));
        }
    }

    public final Pair a(int i, s37 s37Var) {
        s37 s37Var2;
        e47 e47Var = this.a;
        s37 s37Var3 = null;
        if (s37Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= e47Var.c.size()) {
                    s37Var2 = null;
                    break;
                }
                if (((s37) e47Var.c.get(i2)).d == s37Var.d) {
                    Object obj = s37Var.a;
                    Object obj2 = e47Var.b;
                    int i3 = xl8.n;
                    s37Var2 = s37Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (s37Var2 == null) {
                return null;
            }
            s37Var3 = s37Var2;
        }
        return Pair.create(Integer.valueOf(i + e47Var.d), s37Var3);
    }

    @Override // ot3
    public final void h(int i, s37 s37Var, Exception exc) {
        Pair a = a(i, s37Var);
        if (a != null) {
            this.b.j.e(new jl6((Object) this, (Object) a, (Object) exc, (byte) 13));
        }
    }

    @Override // w37
    public final void j(int i, s37 s37Var, gx6 gx6Var) {
        Pair a = a(i, s37Var);
        if (a != null) {
            this.b.j.e(new z37(this, a, gx6Var, (byte) 1));
        }
    }

    @Override // w37
    public final void k(int i, s37 s37Var, gx6 gx6Var) {
        Pair a = a(i, s37Var);
        if (a != null) {
            this.b.j.e(new z37(this, a, gx6Var, (byte) 0));
        }
    }

    @Override // ot3
    public final void n(int i, s37 s37Var, int i2) {
        Pair a = a(i, s37Var);
        if (a != null) {
            this.b.j.e(new le4((Object) this, (Object) a, i2, (byte) 9));
        }
    }

    @Override // w37
    public final void s(int i, s37 s37Var, je6 je6Var, gx6 gx6Var) {
        Pair a = a(i, s37Var);
        if (a != null) {
            this.b.j.e(new a47(this, a, je6Var, gx6Var, (byte) 0));
        }
    }

    @Override // w37
    public final void u(int i, s37 s37Var, je6 je6Var, gx6 gx6Var) {
        Pair a = a(i, s37Var);
        if (a != null) {
            this.b.j.e(new a47(this, a, je6Var, gx6Var, (byte) 1));
        }
    }

    @Override // w37
    public final void w(int i, s37 s37Var, je6 je6Var, gx6 gx6Var, IOException iOException, boolean z) {
        Pair a = a(i, s37Var);
        if (a != null) {
            this.b.j.e(new jca((Object) this, (Object) a, (Object) je6Var, (Object) gx6Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // ot3
    public final void y(int i, s37 s37Var) {
        Pair a = a(i, s37Var);
        if (a != null) {
            this.b.j.e(new b47(this, a, (byte) 1));
        }
    }
}
