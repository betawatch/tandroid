// default package

import java.io.IOException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class l73 implements qd6 {
    public final /* synthetic */ o73 a;

    public /* synthetic */ l73(o73 o73Var) {
        this.a = o73Var;
    }

    public final void a() {
        long j;
        o73 o73Var = this.a;
        synchronized (qnd.b) {
            j = qnd.c ? qnd.d : -9223372036854775807L;
        }
        o73Var.N = j;
        o73Var.z(true);
    }

    @Override // qd6
    public final rd6 f2(td6 td6Var, long j, long j2, IOException iOException, int i) {
        s28 s28Var = (s28) td6Var;
        o73 o73Var = this.a;
        jp jpVar = o73Var.r;
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        jpVar.s(new od6(nd6Var), s28Var.c, iOException, true);
        o73Var.n.getClass();
        o73Var.y(iOException);
        return u07.y;
    }

    @Override // qd6
    public final void g0(td6 td6Var, long j, long j2) {
        s28 s28Var = (s28) td6Var;
        o73 o73Var = this.a;
        nd6 nd6Var = new nd6(s28Var.a, s28Var.b, j);
        b7b b7bVar = s28Var.d;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        o73Var.n.getClass();
        o73Var.r.p(od6Var, s28Var.c);
        o73Var.N = ((Long) s28Var.f).longValue() - j;
        o73Var.z(true);
    }

    @Override // qd6
    public final void w(td6 td6Var, long j, long j2, boolean z) {
        this.a.x((s28) td6Var, j, j2);
    }

    @Override // qd6
    public final void W0(td6 td6Var, long j, long j2, int i) {
    }
}
