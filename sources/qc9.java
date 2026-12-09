// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qc9 extends c9a {
    public final /* synthetic */ sc9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc9(sc9 sc9Var, pc9 pc9Var) {
        super(pc9Var);
        this.e = sc9Var;
    }

    @Override // c9a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
