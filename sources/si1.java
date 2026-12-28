// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class si1 extends m9a {
    public final /* synthetic */ jj1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si1(jj1 jj1Var, ri1 ri1Var) {
        super(ri1Var);
        this.e = jj1Var;
    }

    @Override // m9a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.U = null;
    }
}
