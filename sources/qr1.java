// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qr1 extends m8 {
    public final /* synthetic */ yv1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr1(yv1 yv1Var, or1 or1Var) {
        super(or1Var, -2, -2);
        this.p = yv1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yv1 yv1Var = this.p;
        if (yv1Var.p9 == this) {
            yv1Var.p9 = null;
            yv1Var.u9 = null;
            yv1Var.t9 = null;
            yv1Var.G0.R = true;
            if (yv1Var.q9) {
                yv1Var.F6(false, true, 0.0f);
            } else {
                yv1Var.q9 = true;
            }
            rs1 rs1Var = yv1Var.e0;
            if (rs1Var == null || rs1Var.getEditField() == null) {
                return;
            }
            yv1Var.e0.getEditField().setAllowDrawCursor(true);
        }
    }
}
