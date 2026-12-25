// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cj0 implements bj0 {
    public final /* synthetic */ t2b a;

    public cj0(t2b t2bVar) {
        this.a = t2bVar;
    }

    @Override // bj0
    public final void a(tx2 tx2Var) {
        boolean d = tx2Var.d();
        t2b t2bVar = this.a;
        if (d) {
            t2bVar.j(null, t2bVar.E);
            return;
        }
        ef9 ef9Var = t2bVar.u;
        if (ef9Var != null) {
            ((cc5) ef9Var.b).onConnectionFailed(tx2Var);
        }
    }
}
