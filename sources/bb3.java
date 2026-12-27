// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bb3 implements kn6 {
    public final /* synthetic */ eb3 a;

    public /* synthetic */ bb3(eb3 eb3Var) {
        this.a = eb3Var;
    }

    @Override // kn6
    public final void G(nn6 nn6Var, long j, long j2) {
        yd8 yd8Var = (yd8) nn6Var;
        eb3 eb3Var = this.a;
        hn6 hn6Var = new hn6(yd8Var.a, yd8Var.b, j);
        kkb kkbVar = yd8Var.d;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        eb3Var.n.getClass();
        eb3Var.r.q(in6Var, yd8Var.c);
        eb3Var.N = ((Long) yd8Var.f).longValue() - j;
        eb3Var.z(true);
    }

    @Override // kn6
    public final ln6 M0(nn6 nn6Var, long j, long j2, IOException iOException, int i) {
        yd8 yd8Var = (yd8) nn6Var;
        eb3 eb3Var = this.a;
        jr jrVar = eb3Var.r;
        hn6 hn6Var = new hn6(yd8Var.a, yd8Var.b, j);
        kkb kkbVar = yd8Var.d;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        jrVar.t(new in6(hn6Var), yd8Var.c, iOException, true);
        eb3Var.n.getClass();
        eb3Var.y(iOException);
        return fa7.y;
    }

    public final void a() {
        long j;
        eb3 eb3Var = this.a;
        synchronized (vnf.b) {
            j = vnf.c ? vnf.d : -9223372036854775807L;
        }
        eb3Var.N = j;
        eb3Var.z(true);
    }

    @Override // kn6
    public final void p(nn6 nn6Var, long j, long j2, boolean z) {
        this.a.x((yd8) nn6Var, j, j2);
    }

    @Override // kn6
    public final void v0(nn6 nn6Var, long j, long j2, int i) {
    }
}
