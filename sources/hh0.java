// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hh0 implements gh0 {
    public final /* synthetic */ sna a;

    public hh0(sna snaVar) {
        this.a = snaVar;
    }

    @Override // gh0
    public final void a(cu2 cu2Var) {
        boolean c = cu2Var.c();
        sna snaVar = this.a;
        if (c) {
            snaVar.j(null, snaVar.E);
            return;
        }
        e29 e29Var = snaVar.u;
        if (e29Var != null) {
            ((d25) e29Var.b).onConnectionFailed(cu2Var);
        }
    }
}
