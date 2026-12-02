// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class d99 extends y5a {
    public final /* synthetic */ f99 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d99(f99 f99Var, c99 c99Var) {
        super(c99Var);
        this.e = f99Var;
    }

    @Override // y5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
