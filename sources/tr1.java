// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tr1 extends o8 {
    public final /* synthetic */ hw1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr1(hw1 hw1Var, qr1 qr1Var) {
        super(qr1Var, -2, -2);
        this.p = hw1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        hw1 hw1Var = this.p;
        if (hw1Var.i9 == this) {
            hw1Var.i9 = null;
            hw1Var.n9 = null;
            hw1Var.m9 = null;
            hw1Var.C0.R = true;
            if (hw1Var.j9) {
                hw1Var.z6(false, true, 0.0f);
            } else {
                hw1Var.j9 = true;
            }
            ws1 ws1Var = hw1Var.a0;
            if (ws1Var == null || ws1Var.getEditField() == null) {
                return;
            }
            hw1Var.a0.getEditField().setAllowDrawCursor(true);
        }
    }
}
