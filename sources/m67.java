// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class m67 implements g67, nu3 {
    public final o67 a;
    public final /* synthetic */ p67 b;

    public m67(p67 p67Var, o67 o67Var) {
        this.b = p67Var;
        this.a = o67Var;
    }

    @Override // nu3
    public final void I(int i, c67 c67Var) {
        Pair b = b(i, c67Var);
        if (b != null) {
            this.b.j.e(new l67(this, b, (byte) 0));
        }
    }

    @Override // nu3
    public final void N(int i, c67 c67Var, bm2 bm2Var) {
        Pair b = b(i, c67Var);
        if (b != null) {
            this.b.j.e(new wn6((Object) this, (Object) b, (Object) bm2Var, (byte) 14));
        }
    }

    @Override // g67
    public final void O(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var, int i2) {
        Pair b = b(i, c67Var);
        if (b != null) {
            this.b.j.e(new de7((Object) this, (Object) b, (Object) eh6Var, (Object) rz6Var, i2, (byte) 22));
        }
    }

    @Override // nu3
    public final void a(int i, c67 c67Var, Exception exc) {
        Pair b = b(i, c67Var);
        if (b != null) {
            this.b.j.e(new wn6((Object) this, (Object) b, (Object) exc, (byte) 15));
        }
    }

    public final Pair b(int i, c67 c67Var) {
        c67 c67Var2;
        o67 o67Var = this.a;
        c67 c67Var3 = null;
        if (c67Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= o67Var.c.size()) {
                    c67Var2 = null;
                    break;
                }
                if (((c67) o67Var.c.get(i2)).d == c67Var.d) {
                    Object obj = c67Var.a;
                    Object obj2 = o67Var.b;
                    int i3 = op8.n;
                    c67Var2 = c67Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (c67Var2 == null) {
                return null;
            }
            c67Var3 = c67Var2;
        }
        return Pair.create(Integer.valueOf(i + o67Var.d), c67Var3);
    }

    @Override // g67
    public final void i(int i, c67 c67Var, rz6 rz6Var) {
        Pair b = b(i, c67Var);
        if (b != null) {
            this.b.j.e(new j67(this, b, rz6Var, (byte) 1));
        }
    }

    @Override // g67
    public final void k(int i, c67 c67Var, rz6 rz6Var) {
        Pair b = b(i, c67Var);
        if (b != null) {
            this.b.j.e(new j67(this, b, rz6Var, (byte) 0));
        }
    }

    @Override // nu3
    public final void n(int i, c67 c67Var, int i2) {
        Pair b = b(i, c67Var);
        if (b != null) {
            this.b.j.e(new sf4((Object) this, (Object) b, i2, (byte) 9));
        }
    }

    @Override // g67
    public final void s(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var) {
        Pair b = b(i, c67Var);
        if (b != null) {
            this.b.j.e(new k67(this, b, eh6Var, rz6Var, (byte) 0));
        }
    }

    @Override // g67
    public final void u(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var) {
        Pair b = b(i, c67Var);
        if (b != null) {
            this.b.j.e(new k67(this, b, eh6Var, rz6Var, (byte) 1));
        }
    }

    @Override // g67
    public final void w(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var, IOException iOException, boolean z) {
        Pair b = b(i, c67Var);
        if (b != null) {
            this.b.j.e(new aga((Object) this, (Object) b, (Object) eh6Var, (Object) rz6Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // nu3
    public final void y(int i, c67 c67Var) {
        Pair b = b(i, c67Var);
        if (b != null) {
            this.b.j.e(new l67(this, b, (byte) 1));
        }
    }
}
