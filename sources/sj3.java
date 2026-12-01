// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sj3 extends x5a {
    public final /* synthetic */ yk3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj3(yk3 yk3Var, rj3 rj3Var) {
        super(rj3Var);
        this.e = yk3Var;
    }

    @Override // x5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.N0 = null;
    }
}
