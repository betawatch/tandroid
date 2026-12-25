// default package

import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ib3 implements qn6 {
    public final /* synthetic */ lb3 a;

    public /* synthetic */ ib3(lb3 lb3Var) {
        this.a = lb3Var;
    }

    @Override // qn6
    public final rn6 V(tn6 tn6Var, long j, long j2, IOException iOException, int i) {
        de8 de8Var = (de8) tn6Var;
        lb3 lb3Var = this.a;
        lr lrVar = lb3Var.r;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        lrVar.t(new on6(nn6Var), de8Var.c, iOException, true);
        lb3Var.n.getClass();
        lb3Var.y(iOException);
        return ma7.y;
    }

    public final void a() {
        long j;
        lb3 lb3Var = this.a;
        synchronized (t4e.b) {
            j = t4e.c ? t4e.d : -9223372036854775807L;
        }
        lb3Var.N = j;
        lb3Var.z(true);
    }

    @Override // qn6
    public final void l(tn6 tn6Var, long j, long j2, boolean z) {
        this.a.x((de8) tn6Var, j, j2);
    }

    @Override // qn6
    public final void u(tn6 tn6Var, long j, long j2) {
        de8 de8Var = (de8) tn6Var;
        lb3 lb3Var = this.a;
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        on6 on6Var = new on6(nn6Var);
        lb3Var.n.getClass();
        lb3Var.r.q(on6Var, de8Var.c);
        lb3Var.N = ((Long) de8Var.f).longValue() - j;
        lb3Var.z(true);
    }

    @Override // qn6
    public final void F(tn6 tn6Var, long j, long j2, int i) {
    }
}
