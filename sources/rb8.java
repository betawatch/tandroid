// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rb8 extends c9a {
    public final /* synthetic */ ub8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb8(ub8 ub8Var, qb8 qb8Var) {
        super(qb8Var);
        this.e = ub8Var;
    }

    @Override // c9a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
