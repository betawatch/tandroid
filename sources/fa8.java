// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fa8 extends w7a {
    public final /* synthetic */ ia8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa8(ia8 ia8Var, ea8 ea8Var) {
        super(ea8Var);
        this.e = ia8Var;
    }

    @Override // w7a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
