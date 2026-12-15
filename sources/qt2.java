// default package

import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qt2 implements g67, nu3 {
    public final Integer a;
    public kq b;
    public mu3 c;
    public final /* synthetic */ st2 d;

    public qt2(st2 st2Var, Integer num) {
        this.d = st2Var;
        this.b = st2Var.b(null);
        this.c = new mu3(st2Var.d.c, 0, null);
        this.a = num;
    }

    @Override // nu3
    public final void I(int i, c67 c67Var) {
        if (b(i, c67Var)) {
            this.c.e();
        }
    }

    @Override // nu3
    public final void N(int i, c67 c67Var, bm2 bm2Var) {
        if (b(i, c67Var)) {
            this.c.a(bm2Var);
        }
    }

    @Override // g67
    public final void O(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var, int i2) {
        if (b(i, c67Var)) {
            kq kqVar = this.b;
            kqVar.h(new ao((Object) kqVar, (Object) eh6Var, (Object) c(rz6Var, c67Var), i2, (byte) 5));
        }
    }

    @Override // nu3
    public final void a(int i, c67 c67Var, Exception exc) {
        if (b(i, c67Var)) {
            this.c.d(exc);
        }
    }

    public final boolean b(int i, c67 c67Var) {
        c67 c67Var2;
        Integer num = this.a;
        st2 st2Var = this.d;
        if (c67Var != null) {
            c67Var2 = st2Var.u(num, c67Var);
            if (c67Var2 == null) {
                return false;
            }
        } else {
            c67Var2 = null;
        }
        int w = st2Var.w(i, num);
        kq kqVar = this.b;
        if (kqVar.b != w || !Objects.equals((c67) kqVar.c, c67Var2)) {
            this.b = new kq(st2Var.c.d, w, (Object) c67Var2, (byte) 9);
        }
        mu3 mu3Var = this.c;
        if (mu3Var.a == w && Objects.equals(mu3Var.b, c67Var2)) {
            return true;
        }
        this.c = new mu3(st2Var.d.c, w, c67Var2);
        return true;
    }

    public final rz6 c(rz6 rz6Var, c67 c67Var) {
        long j = rz6Var.f;
        st2 st2Var = this.d;
        Integer num = this.a;
        long v = st2Var.v(j, num);
        long j2 = rz6Var.g;
        long v2 = st2Var.v(j2, num);
        return (v == j && v2 == j2) ? rz6Var : new rz6(rz6Var.a, rz6Var.b, rz6Var.c, rz6Var.d, rz6Var.e, v, v2);
    }

    @Override // g67
    public final void i(int i, c67 c67Var, rz6 rz6Var) {
        if (b(i, c67Var)) {
            kq kqVar = this.b;
            kqVar.h(new jt6(kqVar, c(rz6Var, c67Var), (byte) 8));
        }
    }

    @Override // g67
    public final void k(int i, c67 c67Var, rz6 rz6Var) {
        if (b(i, c67Var)) {
            kq kqVar = this.b;
            rz6 c = c(rz6Var, c67Var);
            c67 c67Var2 = (c67) kqVar.c;
            c67Var2.getClass();
            kqVar.h(new ww2((Object) kqVar, (Object) c67Var2, (Object) c, (byte) 18));
        }
    }

    @Override // nu3
    public final void n(int i, c67 c67Var, int i2) {
        if (b(i, c67Var)) {
            this.c.c(i2);
        }
    }

    @Override // g67
    public final void s(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var) {
        if (b(i, c67Var)) {
            kq kqVar = this.b;
            kqVar.h(new e67(kqVar, eh6Var, c(rz6Var, c67Var), (byte) 1));
        }
    }

    @Override // g67
    public final void u(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var) {
        if (b(i, c67Var)) {
            kq kqVar = this.b;
            kqVar.h(new e67(kqVar, eh6Var, c(rz6Var, c67Var), (byte) 0));
        }
    }

    @Override // g67
    public final void w(int i, c67 c67Var, eh6 eh6Var, rz6 rz6Var, IOException iOException, boolean z) {
        if (b(i, c67Var)) {
            kq kqVar = this.b;
            kqVar.h(new mg(kqVar, eh6Var, c(rz6Var, c67Var), iOException, z));
        }
    }

    @Override // nu3
    public final void y(int i, c67 c67Var) {
        if (b(i, c67Var)) {
            this.c.b();
        }
    }
}
