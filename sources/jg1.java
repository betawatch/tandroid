// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jg1 extends m8 {
    public final /* synthetic */ xg1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg1(xg1 xg1Var, ig1 ig1Var) {
        super(ig1Var, -2, -2);
        this.o = xg1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        xg1 xg1Var = this.o;
        if (xg1Var.H0 != this) {
            return;
        }
        t31.e();
        xg1Var.H0 = null;
    }
}
