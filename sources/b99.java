// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b99 extends x5a {
    public final /* synthetic */ d99 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b99(d99 d99Var, a99 a99Var) {
        super(a99Var);
        this.e = d99Var;
    }

    @Override // x5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.n = null;
    }
}
