// default package

import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class a93 implements dh6 {
    public final /* synthetic */ d93 a;

    public /* synthetic */ a93(d93 d93Var) {
        this.a = d93Var;
    }

    public final void a() {
        long j;
        d93 d93Var = this.a;
        synchronized (xsd.b) {
            j = xsd.c ? xsd.d : -9223372036854775807L;
        }
        d93Var.N = j;
        d93Var.z(true);
    }

    @Override // dh6
    public final void i(gh6 gh6Var, long j, long j2, boolean z) {
        this.a.x((x68) gh6Var, j, j2);
    }

    @Override // dh6
    public final void l(gh6 gh6Var, long j, long j2) {
        x68 x68Var = (x68) gh6Var;
        d93 d93Var = this.a;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        bh6 bh6Var = new bh6(ah6Var);
        d93Var.n.getClass();
        d93Var.r.p(bh6Var, x68Var.c);
        d93Var.N = ((Long) x68Var.f).longValue() - j;
        d93Var.z(true);
    }

    @Override // dh6
    public final eh6 z(gh6 gh6Var, long j, long j2, IOException iOException, int i) {
        x68 x68Var = (x68) gh6Var;
        d93 d93Var = this.a;
        kq kqVar = d93Var.r;
        ah6 ah6Var = new ah6(x68Var.a, x68Var.b, j);
        xbb xbbVar = x68Var.d;
        ah6Var.d = xbbVar.c;
        ah6Var.e = xbbVar.d;
        ah6Var.f = j2;
        ah6Var.g = xbbVar.b;
        kqVar.s(new bh6(ah6Var), x68Var.c, iOException, true);
        d93Var.n.getClass();
        d93Var.y(iOException);
        return v37.y;
    }

    @Override // dh6
    public final void r(gh6 gh6Var, long j, long j2, int i) {
    }
}
