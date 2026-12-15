// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class aad extends d6 {
    public final /* synthetic */ cad a;

    public aad(cad cadVar) {
        this.a = cadVar;
    }

    @Override // d6
    public final void b(int i) {
        cad cadVar = this.a;
        xa7 xa7Var = cadVar.n;
        if (i == -1) {
            cadVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                cad.b0(cadVar.d, xa7Var, cadVar.getParentActivity(), cadVar.r, cadVar.e);
            }
        } else if (xa7Var != null) {
            xa7Var.k.with_my_score = false;
            cadVar.showDialog(qna.B0(cadVar.getParentActivity(), xa7Var, null, false, cadVar.h));
        }
    }
}
