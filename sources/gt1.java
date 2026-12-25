// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gt1 extends o8 {
    public final /* synthetic */ wx1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt1(wx1 wx1Var, et1 et1Var) {
        super(et1Var, -2, -2);
        this.p = wx1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        wx1 wx1Var = this.p;
        if (wx1Var.o9 == this) {
            wx1Var.o9 = null;
            wx1Var.t9 = null;
            wx1Var.s9 = null;
            wx1Var.G0.R = true;
            if (wx1Var.p9) {
                wx1Var.E6(false, true, 0.0f);
            } else {
                wx1Var.p9 = true;
            }
            ju1 ju1Var = wx1Var.e0;
            if (ju1Var == null || ju1Var.getEditField() == null) {
                return;
            }
            wx1Var.e0.getEditField().setAllowDrawCursor(true);
        }
    }
}
