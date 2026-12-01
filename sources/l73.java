// default package

import java.io.IOException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class l73 implements rd6 {
    public final /* synthetic */ o73 a;

    public /* synthetic */ l73(o73 o73Var) {
        this.a = o73Var;
    }

    public final void a() {
        long j;
        o73 o73Var = this.a;
        synchronized (pnd.b) {
            j = pnd.c ? pnd.d : -9223372036854775807L;
        }
        o73Var.N = j;
        o73Var.z(true);
    }

    @Override // rd6
    public final sd6 f2(ud6 ud6Var, long j, long j2, IOException iOException, int i) {
        r28 r28Var = (r28) ud6Var;
        o73 o73Var = this.a;
        jp jpVar = o73Var.r;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        jpVar.s(new pd6(od6Var), r28Var.c, iOException, true);
        o73Var.n.getClass();
        o73Var.y(iOException);
        return v07.y;
    }

    @Override // rd6
    public final void g0(ud6 ud6Var, long j, long j2) {
        r28 r28Var = (r28) ud6Var;
        o73 o73Var = this.a;
        od6 od6Var = new od6(r28Var.a, r28Var.b, j);
        a7b a7bVar = r28Var.d;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        o73Var.n.getClass();
        o73Var.r.p(pd6Var, r28Var.c);
        o73Var.N = ((Long) r28Var.f).longValue() - j;
        o73Var.z(true);
    }

    @Override // rd6
    public final void w(ud6 ud6Var, long j, long j2, boolean z) {
        this.a.x((r28) ud6Var, j, j2);
    }

    @Override // rd6
    public final void W0(ud6 ud6Var, long j, long j2, int i) {
    }
}
