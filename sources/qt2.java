// default package

import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qt2 implements d67, mu3 {
    public final Integer a;
    public kq b;
    public lu3 c;
    public final /* synthetic */ st2 d;

    public qt2(st2 st2Var, Integer num) {
        this.d = st2Var;
        this.b = st2Var.b(null);
        this.c = new lu3(st2Var.d.c, 0, null);
        this.a = num;
    }

    @Override // mu3
    public final void I(int i, z57 z57Var) {
        if (b(i, z57Var)) {
            this.c.e();
        }
    }

    @Override // mu3
    public final void N(int i, z57 z57Var, bm2 bm2Var) {
        if (b(i, z57Var)) {
            this.c.a(bm2Var);
        }
    }

    @Override // d67
    public final void O(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var, int i2) {
        if (b(i, z57Var)) {
            kq kqVar = this.b;
            kqVar.h(new ao((Object) kqVar, (Object) bh6Var, (Object) c(oz6Var, z57Var), i2, (byte) 5));
        }
    }

    @Override // mu3
    public final void a(int i, z57 z57Var, Exception exc) {
        if (b(i, z57Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, z57 z57Var) {
        z57 z57Var2;
        Integer num = this.a;
        st2 st2Var = this.d;
        if (z57Var != null) {
            z57Var2 = st2Var.u(num, z57Var);
            if (z57Var2 == null) {
                return false;
            }
        } else {
            z57Var2 = null;
        }
        int w = st2Var.w(i, num);
        kq kqVar = this.b;
        if (kqVar.b != w || !Objects.equals((z57) kqVar.c, z57Var2)) {
            this.b = new kq(st2Var.c.d, w, (Object) z57Var2, (byte) 9);
        }
        lu3 lu3Var = this.c;
        if (lu3Var.a == w && Objects.equals(lu3Var.b, z57Var2)) {
            return true;
        }
        this.c = new lu3(st2Var.d.c, w, z57Var2);
        return true;
    }

    public final oz6 c(oz6 oz6Var, z57 z57Var) {
        long j = oz6Var.f;
        st2 st2Var = this.d;
        Integer num = this.a;
        long v = st2Var.v(j, num);
        long j2 = oz6Var.g;
        long v2 = st2Var.v(j2, num);
        return (v == j && v2 == j2) ? oz6Var : new oz6(oz6Var.a, oz6Var.b, oz6Var.c, oz6Var.d, oz6Var.e, v, v2);
    }

    @Override // d67
    public final void i(int i, z57 z57Var, oz6 oz6Var) {
        if (b(i, z57Var)) {
            kq kqVar = this.b;
            kqVar.h(new gt6(kqVar, c(oz6Var, z57Var), (byte) 8));
        }
    }

    @Override // d67
    public final void k(int i, z57 z57Var, oz6 oz6Var) {
        if (b(i, z57Var)) {
            kq kqVar = this.b;
            oz6 c = c(oz6Var, z57Var);
            z57 z57Var2 = (z57) kqVar.c;
            z57Var2.getClass();
            kqVar.h(new ww2((Object) kqVar, (Object) z57Var2, (Object) c, (byte) 18));
        }
    }

    @Override // mu3
    public final void n(int i, z57 z57Var, int i2) {
        if (b(i, z57Var)) {
            this.c.c(i2);
        }
    }

    @Override // d67
    public final void s(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var) {
        if (b(i, z57Var)) {
            kq kqVar = this.b;
            kqVar.h(new b67(kqVar, bh6Var, c(oz6Var, z57Var), (byte) 1));
        }
    }

    @Override // d67
    public final void u(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var) {
        if (b(i, z57Var)) {
            kq kqVar = this.b;
            kqVar.h(new b67(kqVar, bh6Var, c(oz6Var, z57Var), (byte) 0));
        }
    }

    @Override // d67
    public final void w(int i, z57 z57Var, bh6 bh6Var, oz6 oz6Var, IOException iOException, boolean z) {
        if (b(i, z57Var)) {
            kq kqVar = this.b;
            kqVar.h(new mg(kqVar, bh6Var, c(oz6Var, z57Var), iOException, z));
        }
    }

    @Override // mu3
    public final void y(int i, z57 z57Var) {
        if (b(i, z57Var)) {
            this.c.b();
        }
    }
}
