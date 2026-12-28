// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fr1 extends m8 {
    public final /* synthetic */ vc9 p;
    public final /* synthetic */ yv1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr1(yv1 yv1Var, xg1 xg1Var, vc9 vc9Var) {
        super(xg1Var, -2, -2);
        this.q = yv1Var;
        this.p = vc9Var;
    }

    @Override // m8
    public final void d(boolean z) {
        super.d(z);
        vc9 vc9Var = this.p;
        if (vc9Var != null) {
            vc9Var.a(z);
        }
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yv1 yv1Var = this.q;
        if (yv1Var.p9 == this) {
            n41 n41Var = n41.x;
            n41 n41Var2 = yv1Var.G1;
            if (n41Var == n41Var2 && n41Var2 != null) {
                n41Var2.b();
                yv1Var.G1 = null;
            }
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
