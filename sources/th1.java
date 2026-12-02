// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class th1 extends y5a {
    public final /* synthetic */ ki1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th1(ki1 ki1Var, sh1 sh1Var) {
        super(sh1Var);
        this.e = ki1Var;
    }

    @Override // y5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
