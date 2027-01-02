// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hq1 extends o8 {
    public final /* synthetic */ o59 p;
    public final /* synthetic */ ku1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq1(ku1 ku1Var, dg1 dg1Var, o59 o59Var) {
        super(dg1Var, -2, -2);
        this.q = ku1Var;
        this.p = o59Var;
    }

    @Override // o8
    public final void d(boolean z) {
        super.d(z);
        o59 o59Var = this.p;
        if (o59Var != null) {
            o59Var.a(z);
        }
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ku1 ku1Var = this.q;
        if (ku1Var.p9 == this) {
            w31 w31Var = w31.x;
            w31 w31Var2 = ku1Var.G1;
            if (w31Var == w31Var2 && w31Var2 != null) {
                w31Var2.b();
                ku1Var.G1 = null;
            }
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
