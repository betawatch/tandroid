// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gi0 implements fi0 {
    public final /* synthetic */ nsa a;

    public gi0(nsa nsaVar) {
        this.a = nsaVar;
    }

    @Override // fi0
    public final void a(vu2 vu2Var) {
        boolean d = vu2Var.d();
        nsa nsaVar = this.a;
        if (d) {
            nsaVar.j(null, nsaVar.E);
            return;
        }
        x6b x6bVar = nsaVar.u;
        if (x6bVar != null) {
            ((x75) x6bVar.b).onConnectionFailed(vu2Var);
        }
    }
}
