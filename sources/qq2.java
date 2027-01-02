// default package

import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qq2 implements g17, ds3 {
    public final Integer a;
    public yq b;
    public cs3 c;
    public final /* synthetic */ sq2 d;

    public qq2(sq2 sq2Var, Integer num) {
        this.d = sq2Var;
        this.b = sq2Var.b(null);
        this.c = new cs3(sq2Var.d.c, 0, null);
        this.a = num;
    }

    @Override // ds3
    public final void H(int i, c17 c17Var, hjh hjhVar) {
        if (d(i, c17Var)) {
            this.c.a(hjhVar);
        }
    }

    @Override // ds3
    public final void J(int i, c17 c17Var) {
        if (d(i, c17Var)) {
            this.c.e();
        }
    }

    @Override // g17
    public final void O(int i, c17 c17Var, sb6 sb6Var, tu6 tu6Var, int i2) {
        if (d(i, c17Var)) {
            yq yqVar = this.b;
            yqVar.m(new po((Object) yqVar, (Object) sb6Var, (Object) g(tu6Var, c17Var), i2, (byte) 5));
        }
    }

    @Override // ds3
    public final void a(int i, c17 c17Var, Exception exc) {
        if (d(i, c17Var)) {
            this.c.d(exc);
        }
    }

    @Override // g17
    public final void b(int i, c17 c17Var, tu6 tu6Var) {
        if (d(i, c17Var)) {
            yq yqVar = this.b;
            yqVar.m(new fi6(yqVar, g(tu6Var, c17Var), (byte) 11));
        }
    }

    @Override // g17
    public final void c(int i, c17 c17Var, tu6 tu6Var) {
        if (d(i, c17Var)) {
            yq yqVar = this.b;
            tu6 g = g(tu6Var, c17Var);
            c17 c17Var2 = (c17) yqVar.c;
            c17Var2.getClass();
            yqVar.m(new st2((Object) yqVar, (Object) c17Var2, (Object) g, (byte) 18));
        }
    }

    public final boolean d(int i, c17 c17Var) {
        c17 c17Var2;
        Integer num = this.a;
        sq2 sq2Var = this.d;
        if (c17Var != null) {
            c17Var2 = sq2Var.u(num, c17Var);
            if (c17Var2 == null) {
                return false;
            }
        } else {
            c17Var2 = null;
        }
        int w = sq2Var.w(i, num);
        yq yqVar = this.b;
        if (yqVar.b != w || !Objects.equals((c17) yqVar.c, c17Var2)) {
            this.b = new yq(sq2Var.c.d, w, (Object) c17Var2, (byte) 10);
        }
        cs3 cs3Var = this.c;
        if (cs3Var.a == w && Objects.equals(cs3Var.b, c17Var2)) {
            return true;
        }
        this.c = new cs3(sq2Var.d.c, w, c17Var2);
        return true;
    }

    @Override // ds3
    public final void e(int i, c17 c17Var, int i2) {
        if (d(i, c17Var)) {
            this.c.c(i2);
        }
    }

    @Override // g17
    public final void f(int i, c17 c17Var, sb6 sb6Var, tu6 tu6Var) {
        if (d(i, c17Var)) {
            yq yqVar = this.b;
            yqVar.m(new e17(yqVar, sb6Var, g(tu6Var, c17Var), (byte) 1));
        }
    }

    public final tu6 g(tu6 tu6Var, c17 c17Var) {
        long j = tu6Var.f;
        sq2 sq2Var = this.d;
        Integer num = this.a;
        long v = sq2Var.v(j, num);
        long j2 = tu6Var.g;
        long v2 = sq2Var.v(j2, num);
        return (v == j && v2 == j2) ? tu6Var : new tu6(tu6Var.a, tu6Var.b, tu6Var.c, tu6Var.d, tu6Var.e, v, v2);
    }

    @Override // g17
    public final void u(int i, c17 c17Var, sb6 sb6Var, tu6 tu6Var) {
        if (d(i, c17Var)) {
            yq yqVar = this.b;
            yqVar.m(new e17(yqVar, sb6Var, g(tu6Var, c17Var), (byte) 0));
        }
    }

    @Override // g17
    public final void w(int i, c17 c17Var, sb6 sb6Var, tu6 tu6Var, IOException iOException, boolean z) {
        if (d(i, c17Var)) {
            yq yqVar = this.b;
            yqVar.m(new nh(yqVar, sb6Var, g(tu6Var, c17Var), iOException, z));
        }
    }

    @Override // ds3
    public final void y(int i, c17 c17Var) {
        if (d(i, c17Var)) {
            this.c.b();
        }
    }
}
