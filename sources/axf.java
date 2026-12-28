// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class axf extends c6 {
    public final /* synthetic */ cxf a;

    public axf(cxf cxfVar) {
        this.a = cxfVar;
    }

    @Override // c6
    public final void b(int i) {
        cxf cxfVar = this.a;
        xa7 xa7Var = cxfVar.n;
        if (i == -1) {
            cxfVar.finishFragment();
            return;
        }
        if (i != 1) {
            if (i == 2) {
                cxf.i0(cxfVar.d, xa7Var, cxfVar.getParentActivity(), cxfVar.r, cxfVar.e);
            }
        } else if (xa7Var != null) {
            xa7Var.k.with_my_score = false;
            cxfVar.showDialog(rma.C0(cxfVar.getParentActivity(), xa7Var, null, false, cxfVar.h));
        }
    }
}
