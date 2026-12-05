// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gi1 extends w7a {
    public final /* synthetic */ xi1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi1(xi1 xi1Var, fi1 fi1Var) {
        super(fi1Var);
        this.e = xi1Var;
    }

    @Override // w7a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
