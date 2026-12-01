// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
