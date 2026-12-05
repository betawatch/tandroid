// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jg1 extends n8 {
    public final /* synthetic */ xg1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg1(xg1 xg1Var, ig1 ig1Var) {
        super(ig1Var, -2, -2);
        this.p = xg1Var;
    }

    @Override // n8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        xg1 xg1Var = this.p;
        if (xg1Var.H0 != this) {
            return;
        }
        u31.e();
        xg1Var.H0 = null;
    }
}
