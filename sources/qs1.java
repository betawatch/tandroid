// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qs1 extends o8 {
    public final /* synthetic */ wk9 p;
    public final /* synthetic */ qx1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs1(qx1 qx1Var, fi1 fi1Var, wk9 wk9Var) {
        super(fi1Var, -2, -2);
        this.q = qx1Var;
        this.p = wk9Var;
    }

    @Override // o8
    public final void d(boolean z) {
        super.d(z);
        wk9 wk9Var = this.p;
        if (wk9Var != null) {
            wk9Var.a(z);
        }
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        qx1 qx1Var = this.q;
        if (qx1Var.p9 == this) {
            p51 p51Var = p51.x;
            p51 p51Var2 = qx1Var.G1;
            if (p51Var == p51Var2 && p51Var2 != null) {
                p51Var2.b();
                qx1Var.G1 = null;
            }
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
