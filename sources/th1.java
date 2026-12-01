// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class th1 extends x5a {
    public final /* synthetic */ ki1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th1(ki1 ki1Var, sh1 sh1Var) {
        super(sh1Var);
        this.e = ki1Var;
    }

    @Override // x5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.R = null;
    }
}
