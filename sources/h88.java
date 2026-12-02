// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
