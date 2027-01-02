// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rq1 extends o8 {
    public final /* synthetic */ ku1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rq1(ku1 ku1Var, qq1 qq1Var) {
        super(qq1Var, -2, -2);
        this.p = ku1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ku1 ku1Var = this.p;
        if (ku1Var.p9 == this) {
            ku1Var.p9 = null;
            ku1Var.u9 = null;
            ku1Var.t9 = null;
            ku1Var.G0.R = true;
            if (ku1Var.q9) {
                ku1Var.F6(false, true, 0.0f);
            } else {
                ku1Var.q9 = true;
            }
            pr1 pr1Var = ku1Var.e0;
            if (pr1Var == null || pr1Var.getEditField() == null) {
                return;
            }
            ku1Var.e0.getEditField().setAllowDrawCursor(true);
        }
    }
}
