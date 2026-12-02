// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class sj3 extends y5a {
    public final /* synthetic */ yk3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj3(yk3 yk3Var, rj3 rj3Var) {
        super(rj3Var);
        this.e = yk3Var;
    }

    @Override // y5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.N0 = null;
    }
}
