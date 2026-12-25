// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bmd extends d6 {
    public final /* synthetic */ dmd a;

    public bmd(dmd dmdVar) {
        this.a = dmdVar;
    }

    @Override // d6
    public final void b(int i) {
        dmd dmdVar = this.a;
        qh7 qh7Var = dmdVar.n;
        if (i == -1) {
            dmdVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                dmd.h0(dmdVar.d, qh7Var, dmdVar.getParentActivity(), dmdVar.r, dmdVar.e);
            }
        } else if (qh7Var != null) {
            qh7Var.k.with_my_score = false;
            dmdVar.showDialog(jwa.C0(dmdVar.getParentActivity(), qh7Var, null, false, dmdVar.h));
        }
    }
}
