// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bt1 extends o8 {
    public final /* synthetic */ qx1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt1(qx1 qx1Var, zs1 zs1Var) {
        super(zs1Var, -2, -2);
        this.p = qx1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        qx1 qx1Var = this.p;
        if (qx1Var.p9 == this) {
            qx1Var.p9 = null;
            qx1Var.u9 = null;
            qx1Var.t9 = null;
            qx1Var.G0.R = true;
            if (qx1Var.q9) {
                qx1Var.F6(false, true, 0.0f);
            } else {
                qx1Var.q9 = true;
            }
            du1 du1Var = qx1Var.e0;
            if (du1Var == null || du1Var.getEditField() == null) {
                return;
            }
            qx1Var.e0.getEditField().setAllowDrawCursor(true);
        }
    }
}
