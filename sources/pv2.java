// default package

import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pv2 implements nc7, cy3 {
    public final Integer a;
    public jr b;
    public by3 c;
    public final /* synthetic */ rv2 d;

    public pv2(rv2 rv2Var, Integer num) {
        this.d = rv2Var;
        this.b = rv2Var.b(null);
        this.c = new by3(rv2Var.d.c, 0, null);
        this.a = num;
    }

    @Override // cy3
    public final void J(int i, jc7 jc7Var) {
        if (b(i, jc7Var)) {
            this.c.e();
        }
    }

    @Override // nc7
    public final void O(int i, jc7 jc7Var, in6 in6Var, b67 b67Var, int i2) {
        if (b(i, jc7Var)) {
            jr jrVar = this.b;
            jrVar.i(new ap((Object) jrVar, (Object) in6Var, (Object) c(b67Var, jc7Var), i2, (byte) 5));
        }
    }

    @Override // cy3
    public final void a(int i, jc7 jc7Var, Exception exc) {
        if (b(i, jc7Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, jc7 jc7Var) {
        jc7 jc7Var2;
        Integer num = this.a;
        rv2 rv2Var = this.d;
        if (jc7Var != null) {
            jc7Var2 = rv2Var.u(num, jc7Var);
            if (jc7Var2 == null) {
                return false;
            }
        } else {
            jc7Var2 = null;
        }
        int w = rv2Var.w(i, num);
        jr jrVar = this.b;
        if (jrVar.b != w || !Objects.equals((jc7) jrVar.c, jc7Var2)) {
            this.b = new jr(rv2Var.c.d, w, (Object) jc7Var2, (byte) 10);
        }
        by3 by3Var = this.c;
        if (by3Var.a == w && Objects.equals(by3Var.b, jc7Var2)) {
            return true;
        }
        this.c = new by3(rv2Var.d.c, w, jc7Var2);
        return true;
    }

    public final b67 c(b67 b67Var, jc7 jc7Var) {
        long j = b67Var.f;
        rv2 rv2Var = this.d;
        Integer num = this.a;
        long v = rv2Var.v(j, num);
        long j2 = b67Var.g;
        long v2 = rv2Var.v(j2, num);
        return (v == j && v2 == j2) ? b67Var : new b67(b67Var.a, b67Var.b, b67Var.c, b67Var.d, b67Var.e, v, v2);
    }

    @Override // nc7
    public final void i(int i, jc7 jc7Var, b67 b67Var) {
        if (b(i, jc7Var)) {
            jr jrVar = this.b;
            jrVar.i(new rt6(jrVar, c(b67Var, jc7Var), (byte) 11));
        }
    }

    @Override // nc7
    public final void j(int i, jc7 jc7Var, b67 b67Var) {
        if (b(i, jc7Var)) {
            jr jrVar = this.b;
            b67 c = c(b67Var, jc7Var);
            jc7 jc7Var2 = (jc7) jrVar.c;
            jc7Var2.getClass();
            jrVar.i(new vy2((Object) jrVar, (Object) jc7Var2, (Object) c, (byte) 18));
        }
    }

    @Override // cy3
    public final void m(int i, jc7 jc7Var, gph gphVar) {
        if (b(i, jc7Var)) {
            this.c.a(gphVar);
        }
    }

    @Override // cy3
    public final void o(int i, jc7 jc7Var, int i2) {
        if (b(i, jc7Var)) {
            this.c.c(i2);
        }
    }

    @Override // nc7
    public final void t(int i, jc7 jc7Var, in6 in6Var, b67 b67Var) {
        if (b(i, jc7Var)) {
            jr jrVar = this.b;
            jrVar.i(new lc7(jrVar, in6Var, c(b67Var, jc7Var), (byte) 1));
        }
    }

    @Override // nc7
    public final void v(int i, jc7 jc7Var, in6 in6Var, b67 b67Var) {
        if (b(i, jc7Var)) {
            jr jrVar = this.b;
            jrVar.i(new lc7(jrVar, in6Var, c(b67Var, jc7Var), (byte) 0));
        }
    }

    @Override // nc7
    public final void x(int i, jc7 jc7Var, in6 in6Var, b67 b67Var, IOException iOException, boolean z) {
        if (b(i, jc7Var)) {
            jr jrVar = this.b;
            jrVar.i(new mh(jrVar, in6Var, c(b67Var, jc7Var), iOException, z));
        }
    }

    @Override // cy3
    public final void z(int i, jc7 jc7Var) {
        if (b(i, jc7Var)) {
            this.c.b();
        }
    }
}
