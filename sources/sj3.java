// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
