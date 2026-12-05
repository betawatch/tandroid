// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lk3 extends w7a {
    public final /* synthetic */ rl3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk3(rl3 rl3Var, kk3 kk3Var) {
        super(kk3Var);
        this.e = rl3Var;
    }

    @Override // w7a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.N0 = null;
    }
}
