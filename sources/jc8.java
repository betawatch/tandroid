// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jc8 extends m9a {
    public final /* synthetic */ mc8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc8(mc8 mc8Var, ic8 ic8Var) {
        super(ic8Var);
        this.e = mc8Var;
    }

    @Override // m9a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.s0 = null;
    }
}
