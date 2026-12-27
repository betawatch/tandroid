// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rs1 extends o8 {
    public final /* synthetic */ vl9 p;
    public final /* synthetic */ rx1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(rx1 rx1Var, gi1 gi1Var, vl9 vl9Var) {
        super(gi1Var, -2, -2);
        this.q = rx1Var;
        this.p = vl9Var;
    }

    @Override // o8
    public final void d(boolean z) {
        super.d(z);
        vl9 vl9Var = this.p;
        if (vl9Var != null) {
            vl9Var.a(z);
        }
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        rx1 rx1Var = this.q;
        if (rx1Var.p9 == this) {
            q51 q51Var = q51.x;
            q51 q51Var2 = rx1Var.G1;
            if (q51Var == q51Var2 && q51Var2 != null) {
                q51Var2.b();
                rx1Var.G1 = null;
            }
            rx1Var.p9 = null;
            rx1Var.u9 = null;
            rx1Var.t9 = null;
            rx1Var.G0.R = true;
            if (rx1Var.q9) {
                rx1Var.F6(false, true, 0.0f);
            } else {
                rx1Var.q9 = true;
            }
            eu1 eu1Var = rx1Var.e0;
            if (eu1Var == null || eu1Var.getEditField() == null) {
                return;
            }
            rx1Var.e0.getEditField().setAllowDrawCursor(true);
        }
    }
}
