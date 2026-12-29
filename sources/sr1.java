// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sr1 extends m8 {
    public final /* synthetic */ yv1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr1(yv1 yv1Var, qr1 qr1Var) {
        super(qr1Var, -2, -2);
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
            ts1 ts1Var = yv1Var.e0;
            if (ts1Var == null || ts1Var.getEditField() == null) {
                return;
            }
            yv1Var.e0.getEditField().setAllowDrawCursor(true);
        }
    }
}
