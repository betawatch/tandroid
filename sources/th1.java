// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
