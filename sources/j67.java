// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class j67 implements d67, mu3 {
    public final l67 a;
    public final /* synthetic */ m67 b;

    public j67(m67 m67Var, l67 l67Var) {
        this.b = m67Var;
        this.a = l67Var;
    }

    @Override // mu3
    public final void I(int i, z57 z57Var) {
        Pair b = b(i, z57Var);
        if (b != null) {
            this.b.j.e(new i67(this, b, (byte) 0));
        }
    }

    @Override // mu3
    public final void N(int i, z57 z57Var, bm2 bm2Var) {
        Pair b = b(i, z57Var);
        if (b != null) {
            this.b.j.e(new tn6((Object) this, (Object) b, (Object) bm2Var, (byte) 14));
        }
    }

    @Override // d67
    public final void O(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var, int i2) {
        Pair b = b(i, z57Var);
        if (b != null) {
            this.b.j.e(new ae7((Object) this, (Object) b, (Object) bh6Var, (Object) oz6Var, i2, (byte) 22));
        }
    }

    @Override // mu3
    public final void a(int i, z57 z57Var, Exception exc) {
        Pair b = b(i, z57Var);
        if (b != null) {
            this.b.j.e(new tn6((Object) this, (Object) b, (Object) exc, (byte) 15));
        }
    }

    public final Pair b(int i, z57 z57Var) {
        z57 z57Var2;
        l67 l67Var = this.a;
        z57 z57Var3 = null;
        if (z57Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= l67Var.c.size()) {
                    z57Var2 = null;
                    break;
                }
                if (((z57) l67Var.c.get(i2)).d == z57Var.d) {
                    Object obj = z57Var.a;
                    Object obj2 = l67Var.b;
                    int i3 = lp8.n;
                    z57Var2 = z57Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (z57Var2 == null) {
                return null;
            }
            z57Var3 = z57Var2;
        }
        return Pair.create(Integer.valueOf(i + l67Var.d), z57Var3);
    }

    @Override // d67
    public final void i(int i, z57 z57Var, oz6 oz6Var) {
        Pair b = b(i, z57Var);
        if (b != null) {
            this.b.j.e(new g67(this, b, oz6Var, (byte) 1));
        }
    }

    @Override // d67
    public final void k(int i, z57 z57Var, oz6 oz6Var) {
        Pair b = b(i, z57Var);
        if (b != null) {
            this.b.j.e(new g67(this, b, oz6Var, (byte) 0));
        }
    }

    @Override // mu3
    public final void n(int i, z57 z57Var, int i2) {
        Pair b = b(i, z57Var);
        if (b != null) {
            this.b.j.e(new rf4((Object) this, (Object) b, i2, (byte) 9));
        }
    }

    @Override // d67
    public final void s(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var) {
        Pair b = b(i, z57Var);
        if (b != null) {
            this.b.j.e(new h67(this, b, bh6Var, oz6Var, (byte) 0));
        }
    }

    @Override // d67
    public final void u(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var) {
        Pair b = b(i, z57Var);
        if (b != null) {
            this.b.j.e(new h67(this, b, bh6Var, oz6Var, (byte) 1));
        }
    }

    @Override // d67
    public final void w(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var, IOException iOException, boolean z) {
        Pair b = b(i, z57Var);
        if (b != null) {
            this.b.j.e(new xfa((Object) this, (Object) b, (Object) bh6Var, (Object) oz6Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // mu3
    public final void y(int i, z57 z57Var) {
        Pair b = b(i, z57Var);
        if (b != null) {
            this.b.j.e(new i67(this, b, (byte) 1));
        }
    }
}
