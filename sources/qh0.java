// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qh0 implements ph0 {
    public final /* synthetic */ wsa a;

    public qh0(wsa wsaVar) {
        this.a = wsaVar;
    }

    @Override // ph0
    public final void a(av2 av2Var) {
        boolean c = av2Var.c();
        wsa wsaVar = this.a;
        if (c) {
            wsaVar.j(null, wsaVar.E);
            return;
        }
        fu8 fu8Var = wsaVar.u;
        if (fu8Var != null) {
            ((o55) fu8Var.b).onConnectionFailed(av2Var);
        }
    }
}
