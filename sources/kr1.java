// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kr1 extends m8 {
    public final /* synthetic */ cw1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr1(cw1 cw1Var, ir1 ir1Var) {
        super(ir1Var, -2, -2);
        this.o = cw1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        cw1 cw1Var = this.o;
        if (cw1Var.i9 == this) {
            cw1Var.i9 = null;
            cw1Var.n9 = null;
            cw1Var.m9 = null;
            cw1Var.C0.R = true;
            if (cw1Var.j9) {
                cw1Var.y6(false, true, 0.0f);
            } else {
                cw1Var.j9 = true;
            }
            os1 os1Var = cw1Var.a0;
            if (os1Var == null || os1Var.getEditField() == null) {
                return;
            }
            cw1Var.a0.getEditField().setAllowDrawCursor(true);
        }
    }
}
