// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n7d extends d6 {
    public final /* synthetic */ p7d a;

    public n7d(p7d p7dVar) {
        this.a = p7dVar;
    }

    @Override // d6
    public final void b(int i) {
        p7d p7dVar = this.a;
        e97 e97Var = p7dVar.n;
        if (i == -1) {
            p7dVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                p7d.a0(p7dVar.d, e97Var, p7dVar.getParentActivity(), p7dVar.r, p7dVar.e);
            }
        } else if (e97Var != null) {
            e97Var.k.with_my_score = false;
            p7dVar.showDialog(fla.B0(p7dVar.getParentActivity(), e97Var, null, false, p7dVar.h));
        }
    }
}
