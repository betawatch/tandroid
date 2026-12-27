// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hd7 implements bd7, dy3 {
    public final jd7 a;
    public final /* synthetic */ kd7 b;

    public hd7(kd7 kd7Var, jd7 jd7Var) {
        this.b = kd7Var;
        this.a = jd7Var;
    }

    @Override // dy3
    public final void J(int i, xc7 xc7Var) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new gd7(this, b, (byte) 0));
        }
    }

    @Override // bd7
    public final void O(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var, int i2) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new tk7((Object) this, (Object) b, (Object) kn6Var, (Object) p67Var, i2, (byte) 22));
        }
    }

    @Override // dy3
    public final void a(int i, xc7 xc7Var, Exception exc) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new rt6((Object) this, (Object) b, (Object) exc, (byte) 19));
        }
    }

    public final Pair b(int i, xc7 xc7Var) {
        xc7 xc7Var2;
        jd7 jd7Var = this.a;
        xc7 xc7Var3 = null;
        if (xc7Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= jd7Var.c.size()) {
                    xc7Var2 = null;
                    break;
                }
                if (((xc7) jd7Var.c.get(i2)).d == xc7Var.d) {
                    Object obj = xc7Var.a;
                    Object obj2 = jd7Var.b;
                    int i3 = nx8.n;
                    xc7Var2 = xc7Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (xc7Var2 == null) {
                return null;
            }
            xc7Var3 = xc7Var2;
        }
        return Pair.create(Integer.valueOf(i + jd7Var.d), xc7Var3);
    }

    @Override // bd7
    public final void i(int i, xc7 xc7Var, p67 p67Var) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new ed7(this, b, p67Var, (byte) 1));
        }
    }

    @Override // bd7
    public final void j(int i, xc7 xc7Var, p67 p67Var) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new ed7(this, b, p67Var, (byte) 0));
        }
    }

    @Override // dy3
    public final void m(int i, xc7 xc7Var, vqh vqhVar) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new rt6((Object) this, (Object) b, (Object) vqhVar, (byte) 18));
        }
    }

    @Override // dy3
    public final void o(int i, xc7 xc7Var, int i2) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new ck4((Object) this, (Object) b, i2, (byte) 9));
        }
    }

    @Override // bd7
    public final void t(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new fd7(this, b, kn6Var, p67Var, (byte) 0));
        }
    }

    @Override // bd7
    public final void v(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new fd7(this, b, kn6Var, p67Var, (byte) 1));
        }
    }

    @Override // bd7
    public final void x(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var, IOException iOException, boolean z) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new roa((Object) this, (Object) b, (Object) kn6Var, (Object) p67Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // dy3
    public final void z(int i, xc7 xc7Var) {
        Pair b = b(i, xc7Var);
        if (b != null) {
            this.b.j.f(new gd7(this, b, (byte) 1));
        }
    }
}
