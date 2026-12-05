// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jr1 extends n8 {
    public final /* synthetic */ bw1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr1(bw1 bw1Var, hr1 hr1Var) {
        super(hr1Var, -2, -2);
        this.p = bw1Var;
    }

    @Override // n8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        bw1 bw1Var = this.p;
        if (bw1Var.i9 == this) {
            bw1Var.i9 = null;
            bw1Var.n9 = null;
            bw1Var.m9 = null;
            bw1Var.C0.R = true;
            if (bw1Var.j9) {
                bw1Var.y6(false, true, 0.0f);
            } else {
                bw1Var.j9 = true;
            }
            ns1 ns1Var = bw1Var.a0;
            if (ns1Var == null || ns1Var.getEditField() == null) {
                return;
            }
            bw1Var.a0.getEditField().setAllowDrawCursor(true);
        }
    }
}
