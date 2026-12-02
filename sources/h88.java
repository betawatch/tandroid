// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class h88 extends y5a {
    public final /* synthetic */ k88 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h88(k88 k88Var, g88 g88Var) {
        super(g88Var);
        this.e = k88Var;
    }

    @Override // y5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.p0 = null;
    }
}
