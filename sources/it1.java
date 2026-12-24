// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class it1 extends o8 {
    public final /* synthetic */ yx1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it1(yx1 yx1Var, gt1 gt1Var) {
        super(gt1Var, -2, -2);
        this.p = yx1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yx1 yx1Var = this.p;
        if (yx1Var.o9 == this) {
            yx1Var.o9 = null;
            yx1Var.t9 = null;
            yx1Var.s9 = null;
            yx1Var.G0.R = true;
            if (yx1Var.p9) {
                yx1Var.E6(false, true, 0.0f);
            } else {
                yx1Var.p9 = true;
            }
            lu1 lu1Var = yx1Var.e0;
            if (lu1Var == null || lu1Var.getEditField() == null) {
                return;
            }
            yx1Var.e0.getEditField().setAllowDrawCursor(true);
        }
    }
}
