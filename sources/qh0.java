// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qh0 implements ph0 {
    public final /* synthetic */ fua a;

    public qh0(fua fuaVar) {
        this.a = fuaVar;
    }

    @Override // ph0
    public final void a(mv2 mv2Var) {
        boolean c = mv2Var.c();
        fua fuaVar = this.a;
        if (c) {
            fuaVar.j(null, fuaVar.E);
            return;
        }
        fv8 fv8Var = fuaVar.u;
        if (fv8Var != null) {
            ((e65) fv8Var.b).onConnectionFailed(mv2Var);
        }
    }
}
