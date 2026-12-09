// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qi1 extends c9a {
    public final /* synthetic */ hj1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi1(hj1 hj1Var, pi1 pi1Var) {
        super(pi1Var);
        this.e = hj1Var;
    }

    @Override // c9a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
