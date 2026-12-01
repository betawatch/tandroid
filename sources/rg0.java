// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rg0 implements qg0 {
    public final /* synthetic */ xpa a;

    public rg0(xpa xpaVar) {
        this.a = xpaVar;
    }

    @Override // qg0
    public final void a(zt2 zt2Var) {
        boolean c = zt2Var.c();
        xpa xpaVar = this.a;
        if (c) {
            xpaVar.j(null, xpaVar.E);
            return;
        }
        qu8 qu8Var = xpaVar.u;
        if (qu8Var != null) {
            ((b35) qu8Var.b).onConnectionFailed(zt2Var);
        }
    }
}
