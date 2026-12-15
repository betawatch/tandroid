// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class g67 implements a67, ku3 {
    public final i67 a;
    public final /* synthetic */ j67 b;

    public g67(j67 j67Var, i67 i67Var) {
        this.b = j67Var;
        this.a = i67Var;
    }

    @Override // ku3
    public final void I(int i, w57 w57Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new f67(this, b, (byte) 0));
        }
    }

    @Override // ku3
    public final void N(int i, w57 w57Var, bm2 bm2Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new rn6((Object) this, (Object) b, (Object) bm2Var, (byte) 14));
        }
    }

    @Override // a67
    public final void O(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var, int i2) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new xd7((Object) this, (Object) b, (Object) zg6Var, (Object) lz6Var, i2, (byte) 22));
        }
    }

    @Override // ku3
    public final void a(int i, w57 w57Var, Exception exc) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new rn6((Object) this, (Object) b, (Object) exc, (byte) 15));
        }
    }

    public final Pair b(int i, w57 w57Var) {
        w57 w57Var2;
        i67 i67Var = this.a;
        w57 w57Var3 = null;
        if (w57Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= i67Var.c.size()) {
                    w57Var2 = null;
                    break;
                }
                if (((w57) i67Var.c.get(i2)).d == w57Var.d) {
                    Object obj = w57Var.a;
                    Object obj2 = i67Var.b;
                    int i3 = ip8.n;
                    w57Var2 = w57Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (w57Var2 == null) {
                return null;
            }
            w57Var3 = w57Var2;
        }
        return Pair.create(Integer.valueOf(i + i67Var.d), w57Var3);
    }

    @Override // a67
    public final void i(int i, w57 w57Var, lz6 lz6Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new d67(this, b, lz6Var, (byte) 1));
        }
    }

    @Override // a67
    public final void k(int i, w57 w57Var, lz6 lz6Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new d67(this, b, lz6Var, (byte) 0));
        }
    }

    @Override // ku3
    public final void n(int i, w57 w57Var, int i2) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new pf4((Object) this, (Object) b, i2, (byte) 9));
        }
    }

    @Override // a67
    public final void s(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new e67(this, b, zg6Var, lz6Var, (byte) 0));
        }
    }

    @Override // a67
    public final void u(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new e67(this, b, zg6Var, lz6Var, (byte) 1));
        }
    }

    @Override // a67
    public final void w(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var, IOException iOException, boolean z) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new ufa((Object) this, (Object) b, (Object) zg6Var, (Object) lz6Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // ku3
    public final void y(int i, w57 w57Var) {
        Pair b = b(i, w57Var);
        if (b != null) {
            this.b.j.e(new f67(this, b, (byte) 1));
        }
    }
}
