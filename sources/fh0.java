// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fh0 implements eh0 {
    public final /* synthetic */ ura a;

    public fh0(ura uraVar) {
        this.a = uraVar;
    }

    @Override // eh0
    public final void a(su2 su2Var) {
        boolean c = su2Var.c();
        ura uraVar = this.a;
        if (c) {
            uraVar.j(null, uraVar.E);
            return;
        }
        ct8 ct8Var = uraVar.u;
        if (ct8Var != null) {
            ((e45) ct8Var.b).onConnectionFailed(su2Var);
        }
    }
}
