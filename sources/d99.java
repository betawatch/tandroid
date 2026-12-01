// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
