// default package

import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class a93 implements bh6 {
    public final /* synthetic */ d93 a;

    public /* synthetic */ a93(d93 d93Var) {
        this.a = d93Var;
    }

    public final void a() {
        long j;
        d93 d93Var = this.a;
        synchronized (nsd.b) {
            j = nsd.c ? nsd.d : -9223372036854775807L;
        }
        d93Var.N = j;
        d93Var.z(true);
    }

    @Override // bh6
    public final void i(eh6 eh6Var, long j, long j2, boolean z) {
        this.a.x((u68) eh6Var, j, j2);
    }

    @Override // bh6
    public final void l(eh6 eh6Var, long j, long j2) {
        u68 u68Var = (u68) eh6Var;
        d93 d93Var = this.a;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        zg6 zg6Var = new zg6(yg6Var);
        d93Var.n.getClass();
        d93Var.r.p(zg6Var, u68Var.c);
        d93Var.N = ((Long) u68Var.f).longValue() - j;
        d93Var.z(true);
    }

    @Override // bh6
    public final ch6 z(eh6 eh6Var, long j, long j2, IOException iOException, int i) {
        u68 u68Var = (u68) eh6Var;
        d93 d93Var = this.a;
        kq kqVar = d93Var.r;
        yg6 yg6Var = new yg6(u68Var.a, u68Var.b, j);
        ubb ubbVar = u68Var.d;
        yg6Var.d = ubbVar.c;
        yg6Var.e = ubbVar.d;
        yg6Var.f = j2;
        yg6Var.g = ubbVar.b;
        kqVar.s(new zg6(yg6Var), u68Var.c, iOException, true);
        d93Var.n.getClass();
        d93Var.y(iOException);
        return s37.y;
    }

    @Override // bh6
    public final void r(eh6 eh6Var, long j, long j2, int i) {
    }
}
