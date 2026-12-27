// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tc7 implements nc7, cy3 {
    public final vc7 a;
    public final /* synthetic */ wc7 b;

    public tc7(wc7 wc7Var, vc7 vc7Var) {
        this.b = wc7Var;
        this.a = vc7Var;
    }

    @Override // cy3
    public final void J(int i, jc7 jc7Var) {
        Pair b = b(i, jc7Var);
        if (b != null) {
            this.b.j.f(new sc7(this, b, (byte) 0));
        }
    }

    @Override // nc7
    public final void O(int i, jc7 jc7Var, in6 in6Var, b67 b67Var, int i2) {
        Pair b = b(i, jc7Var);
        if (b != null) {
            this.b.j.f(new ek7((Object) this, (Object) b, (Object) in6Var, (Object) b67Var, i2, (byte) 22));
        }
    }

    @Override // cy3
    public final void a(int i, jc7 jc7Var, Exception exc) {
        Pair b = b(i, jc7Var);
        if (b != null) {
            this.b.j.f(new pt6((Object) this, (Object) b, (Object) exc, (byte) 19));
        }
    }

    public final Pair b(int i, jc7 jc7Var) {
        jc7 jc7Var2;
        vc7 vc7Var = this.a;
        jc7 jc7Var3 = null;
        if (jc7Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= vc7Var.c.size()) {
                    jc7Var2 = null;
                    break;
                }
                if (((jc7) vc7Var.c.get(i2)).d == jc7Var.d) {
                    Object obj = jc7Var.a;
                    Object obj2 = vc7Var.b;
                    int i3 = nw8.n;
                    jc7Var2 = jc7Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (jc7Var2 == null) {
                return null;
            }
            jc7Var3 = jc7Var2;
        }
        return Pair.create(Integer.valueOf(i + vc7Var.d), jc7Var3);
    }

    @Override // nc7
    public final void i(int i, jc7 jc7Var, b67 b67Var) {
        Pair b = b(i, jc7Var);
        if (b != null) {
            this.b.j.f(new qc7(this, b, b67Var, (byte) 1));
        }
    }

    @Override // nc7
    public final void j(int i, jc7 jc7Var, b67 b67Var) {
        Pair b = b(i, jc7Var);
        if (b != null) {
            this.b.j.f(new qc7(this, b, b67Var, (byte) 0));
        }
    }

    @Override // cy3
    public final void m(int i, jc7 jc7Var, gph gphVar) {
        Pair b = b(i, jc7Var);
        if (b != null) {
            this.b.j.f(new pt6((Object) this, (Object) b, (Object) gphVar, (byte) 18));
        }
    }

    @Override // cy3
    public final void o(int i, jc7 jc7Var, int i2) {
        Pair b = b(i, jc7Var);
        if (b != null) {
            this.b.j.f(new bk4((Object) this, (Object) b, i2, (byte) 9));
        }
    }

    @Override // nc7
    public final void t(int i, jc7 jc7Var, in6 in6Var, b67 b67Var) {
        Pair b = b(i, jc7Var);
        if (b != null) {
            this.b.j.f(new rc7(this, b, in6Var, b67Var, (byte) 0));
        }
    }

    @Override // nc7
    public final void v(int i, jc7 jc7Var, in6 in6Var, b67 b67Var) {
        Pair b = b(i, jc7Var);
        if (b != null) {
            this.b.j.f(new rc7(this, b, in6Var, b67Var, (byte) 1));
        }
    }

    @Override // nc7
    public final void x(int i, jc7 jc7Var, in6 in6Var, b67 b67Var, IOException iOException, boolean z) {
        Pair b = b(i, jc7Var);
        if (b != null) {
            this.b.j.f(new sna((Object) this, (Object) b, (Object) in6Var, (Object) b67Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // cy3
    public final void z(int i, jc7 jc7Var) {
        Pair b = b(i, jc7Var);
        if (b != null) {
            this.b.j.f(new sc7(this, b, (byte) 1));
        }
    }
}
