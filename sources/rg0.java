// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class rg0 implements qg0 {
    public final /* synthetic */ ypa a;

    public rg0(ypa ypaVar) {
        this.a = ypaVar;
    }

    @Override // qg0
    public final void a(zt2 zt2Var) {
        boolean c = zt2Var.c();
        ypa ypaVar = this.a;
        if (c) {
            ypaVar.j(null, ypaVar.E);
            return;
        }
        ru8 ru8Var = ypaVar.u;
        if (ru8Var != null) {
            ((a35) ru8Var.b).onConnectionFailed(zt2Var);
        }
    }
}
