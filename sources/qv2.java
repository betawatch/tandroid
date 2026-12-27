// default package

import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qv2 implements bd7, dy3 {
    public final Integer a;
    public jr b;
    public cy3 c;
    public final /* synthetic */ sv2 d;

    public qv2(sv2 sv2Var, Integer num) {
        this.d = sv2Var;
        this.b = sv2Var.b(null);
        this.c = new cy3(sv2Var.d.c, 0, null);
        this.a = num;
    }

    @Override // dy3
    public final void J(int i, xc7 xc7Var) {
        if (b(i, xc7Var)) {
            this.c.e();
        }
    }

    @Override // bd7
    public final void O(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var, int i2) {
        if (b(i, xc7Var)) {
            jr jrVar = this.b;
            jrVar.i(new ap((Object) jrVar, (Object) kn6Var, (Object) c(p67Var, xc7Var), i2, (byte) 5));
        }
    }

    @Override // dy3
    public final void a(int i, xc7 xc7Var, Exception exc) {
        if (b(i, xc7Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, xc7 xc7Var) {
        xc7 xc7Var2;
        Integer num = this.a;
        sv2 sv2Var = this.d;
        if (xc7Var != null) {
            xc7Var2 = sv2Var.u(num, xc7Var);
            if (xc7Var2 == null) {
                return false;
            }
        } else {
            xc7Var2 = null;
        }
        int w = sv2Var.w(i, num);
        jr jrVar = this.b;
        if (jrVar.b != w || !Objects.equals((xc7) jrVar.c, xc7Var2)) {
            this.b = new jr(sv2Var.c.d, w, (Object) xc7Var2, (byte) 10);
        }
        cy3 cy3Var = this.c;
        if (cy3Var.a == w && Objects.equals(cy3Var.b, xc7Var2)) {
            return true;
        }
        this.c = new cy3(sv2Var.d.c, w, xc7Var2);
        return true;
    }

    public final p67 c(p67 p67Var, xc7 xc7Var) {
        long j = p67Var.f;
        sv2 sv2Var = this.d;
        Integer num = this.a;
        long v = sv2Var.v(j, num);
        long j2 = p67Var.g;
        long v2 = sv2Var.v(j2, num);
        return (v == j && v2 == j2) ? p67Var : new p67(p67Var.a, p67Var.b, p67Var.c, p67Var.d, p67Var.e, v, v2);
    }

    @Override // bd7
    public final void i(int i, xc7 xc7Var, p67 p67Var) {
        if (b(i, xc7Var)) {
            jr jrVar = this.b;
            jrVar.i(new tt6(jrVar, c(p67Var, xc7Var), (byte) 11));
        }
    }

    @Override // bd7
    public final void j(int i, xc7 xc7Var, p67 p67Var) {
        if (b(i, xc7Var)) {
            jr jrVar = this.b;
            p67 c = c(p67Var, xc7Var);
            xc7 xc7Var2 = (xc7) jrVar.c;
            xc7Var2.getClass();
            jrVar.i(new wy2((Object) jrVar, (Object) xc7Var2, (Object) c, (byte) 18));
        }
    }

    @Override // dy3
    public final void m(int i, xc7 xc7Var, vqh vqhVar) {
        if (b(i, xc7Var)) {
            this.c.a(vqhVar);
        }
    }

    @Override // dy3
    public final void o(int i, xc7 xc7Var, int i2) {
        if (b(i, xc7Var)) {
            this.c.c(i2);
        }
    }

    @Override // bd7
    public final void t(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var) {
        if (b(i, xc7Var)) {
            jr jrVar = this.b;
            jrVar.i(new zc7(jrVar, kn6Var, c(p67Var, xc7Var), (byte) 1));
        }
    }

    @Override // bd7
    public final void v(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var) {
        if (b(i, xc7Var)) {
            jr jrVar = this.b;
            jrVar.i(new zc7(jrVar, kn6Var, c(p67Var, xc7Var), (byte) 0));
        }
    }

    @Override // bd7
    public final void x(int i, xc7 xc7Var, kn6 kn6Var, p67 p67Var, IOException iOException, boolean z) {
        if (b(i, xc7Var)) {
            jr jrVar = this.b;
            jrVar.i(new mh(jrVar, kn6Var, c(p67Var, xc7Var), iOException, z));
        }
    }

    @Override // dy3
    public final void z(int i, xc7 xc7Var) {
        if (b(i, xc7Var)) {
            this.c.b();
        }
    }
}
