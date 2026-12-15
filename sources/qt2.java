// default package

import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qt2 implements a67, ku3 {
    public final Integer a;
    public kq b;
    public ju3 c;
    public final /* synthetic */ st2 d;

    public qt2(st2 st2Var, Integer num) {
        this.d = st2Var;
        this.b = st2Var.b(null);
        this.c = new ju3(st2Var.d.c, 0, null);
        this.a = num;
    }

    @Override // ku3
    public final void I(int i, w57 w57Var) {
        if (b(i, w57Var)) {
            this.c.e();
        }
    }

    @Override // ku3
    public final void N(int i, w57 w57Var, bm2 bm2Var) {
        if (b(i, w57Var)) {
            this.c.a(bm2Var);
        }
    }

    @Override // a67
    public final void O(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var, int i2) {
        if (b(i, w57Var)) {
            kq kqVar = this.b;
            kqVar.h(new ao((Object) kqVar, (Object) zg6Var, (Object) c(lz6Var, w57Var), i2, (byte) 5));
        }
    }

    @Override // ku3
    public final void a(int i, w57 w57Var, Exception exc) {
        if (b(i, w57Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, w57 w57Var) {
        w57 w57Var2;
        Integer num = this.a;
        st2 st2Var = this.d;
        if (w57Var != null) {
            w57Var2 = st2Var.u(num, w57Var);
            if (w57Var2 == null) {
                return false;
            }
        } else {
            w57Var2 = null;
        }
        int w = st2Var.w(i, num);
        kq kqVar = this.b;
        if (kqVar.b != w || !Objects.equals((w57) kqVar.c, w57Var2)) {
            this.b = new kq(st2Var.c.d, w, (Object) w57Var2, (byte) 9);
        }
        ju3 ju3Var = this.c;
        if (ju3Var.a == w && Objects.equals(ju3Var.b, w57Var2)) {
            return true;
        }
        this.c = new ju3(st2Var.d.c, w, w57Var2);
        return true;
    }

    public final lz6 c(lz6 lz6Var, w57 w57Var) {
        long j = lz6Var.f;
        st2 st2Var = this.d;
        Integer num = this.a;
        long v = st2Var.v(j, num);
        long j2 = lz6Var.g;
        long v2 = st2Var.v(j2, num);
        return (v == j && v2 == j2) ? lz6Var : new lz6(lz6Var.a, lz6Var.b, lz6Var.c, lz6Var.d, lz6Var.e, v, v2);
    }

    @Override // a67
    public final void i(int i, w57 w57Var, lz6 lz6Var) {
        if (b(i, w57Var)) {
            kq kqVar = this.b;
            kqVar.h(new et6(kqVar, c(lz6Var, w57Var), (byte) 8));
        }
    }

    @Override // a67
    public final void k(int i, w57 w57Var, lz6 lz6Var) {
        if (b(i, w57Var)) {
            kq kqVar = this.b;
            lz6 c = c(lz6Var, w57Var);
            w57 w57Var2 = (w57) kqVar.c;
            w57Var2.getClass();
            kqVar.h(new ww2((Object) kqVar, (Object) w57Var2, (Object) c, (byte) 18));
        }
    }

    @Override // ku3
    public final void n(int i, w57 w57Var, int i2) {
        if (b(i, w57Var)) {
            this.c.c(i2);
        }
    }

    @Override // a67
    public final void s(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var) {
        if (b(i, w57Var)) {
            kq kqVar = this.b;
            kqVar.h(new y57(kqVar, zg6Var, c(lz6Var, w57Var), (byte) 1));
        }
    }

    @Override // a67
    public final void u(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var) {
        if (b(i, w57Var)) {
            kq kqVar = this.b;
            kqVar.h(new y57(kqVar, zg6Var, c(lz6Var, w57Var), (byte) 0));
        }
    }

    @Override // a67
    public final void w(int i, w57 w57Var, zg6 zg6Var, lz6 lz6Var, IOException iOException, boolean z) {
        if (b(i, w57Var)) {
            kq kqVar = this.b;
            kqVar.h(new mg(kqVar, zg6Var, c(lz6Var, w57Var), iOException, z));
        }
    }

    @Override // ku3
    public final void y(int i, w57 w57Var) {
        if (b(i, w57Var)) {
            this.c.b();
        }
    }
}
