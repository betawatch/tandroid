// default package

import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m17 implements g17, ds3 {
    public final o17 a;
    public final /* synthetic */ p17 b;

    public m17(p17 p17Var, o17 o17Var) {
        this.b = p17Var;
        this.a = o17Var;
    }

    @Override // ds3
    public final void H(int i, c17 c17Var, hjh hjhVar) {
        Pair d = d(i, c17Var);
        if (d != null) {
            this.b.j.f(new yh6(this, d, hjhVar, (byte) 19));
        }
    }

    @Override // ds3
    public final void J(int i, c17 c17Var) {
        Pair d = d(i, c17Var);
        if (d != null) {
            this.b.j.f(new l17(this, d, (byte) 0));
        }
    }

    @Override // g17
    public final void O(int i, c17 c17Var, sb6 sb6Var, tu6 tu6Var, int i2) {
        Pair d = d(i, c17Var);
        if (d != null) {
            this.b.j.f(new h87((Object) this, (Object) d, (Object) sb6Var, (Object) tu6Var, i2, (byte) 22));
        }
    }

    @Override // ds3
    public final void a(int i, c17 c17Var, Exception exc) {
        Pair d = d(i, c17Var);
        if (d != null) {
            this.b.j.f(new yh6(this, d, exc, (byte) 20));
        }
    }

    @Override // g17
    public final void b(int i, c17 c17Var, tu6 tu6Var) {
        Pair d = d(i, c17Var);
        if (d != null) {
            this.b.j.f(new j17(this, d, tu6Var, (byte) 1));
        }
    }

    @Override // g17
    public final void c(int i, c17 c17Var, tu6 tu6Var) {
        Pair d = d(i, c17Var);
        if (d != null) {
            this.b.j.f(new j17(this, d, tu6Var, (byte) 0));
        }
    }

    public final Pair d(int i, c17 c17Var) {
        c17 c17Var2;
        o17 o17Var = this.a;
        c17 c17Var3 = null;
        if (c17Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= o17Var.c.size()) {
                    c17Var2 = null;
                    break;
                }
                if (((c17) o17Var.c.get(i2)).d == c17Var.d) {
                    Object obj = c17Var.a;
                    Object obj2 = o17Var.b;
                    int i3 = hj8.n;
                    c17Var2 = c17Var.a(Pair.create(obj2, obj));
                    break;
                }
                i2++;
            }
            if (c17Var2 == null) {
                return null;
            }
            c17Var3 = c17Var2;
        }
        return Pair.create(Integer.valueOf(i + o17Var.d), c17Var3);
    }

    @Override // ds3
    public final void e(int i, c17 c17Var, int i2) {
        Pair d = d(i, c17Var);
        if (d != null) {
            this.b.j.f(new oc4((Object) this, (Object) d, i2, (byte) 9));
        }
    }

    @Override // g17
    public final void f(int i, c17 c17Var, sb6 sb6Var, tu6 tu6Var) {
        Pair d = d(i, c17Var);
        if (d != null) {
            this.b.j.f(new k17(this, d, sb6Var, tu6Var, (byte) 0));
        }
    }

    @Override // g17
    public final void u(int i, c17 c17Var, sb6 sb6Var, tu6 tu6Var) {
        Pair d = d(i, c17Var);
        if (d != null) {
            this.b.j.f(new k17(this, d, sb6Var, tu6Var, (byte) 1));
        }
    }

    @Override // g17
    public final void w(int i, c17 c17Var, sb6 sb6Var, tu6 tu6Var, IOException iOException, boolean z) {
        Pair d = d(i, c17Var);
        if (d != null) {
            this.b.j.f(new d6a((Object) this, (Object) d, (Object) sb6Var, (Object) tu6Var, (Serializable) iOException, z, (byte) 10));
        }
    }

    @Override // ds3
    public final void y(int i, c17 c17Var) {
        Pair d = d(i, c17Var);
        if (d != null) {
            this.b.j.f(new l17(this, d, (byte) 1));
        }
    }
}
