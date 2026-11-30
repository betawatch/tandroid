// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kf1 extends m8 {
    public final /* synthetic */ yf1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf1(yf1 yf1Var, jf1 jf1Var) {
        super(jf1Var, -2, -2);
        this.o = yf1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        yf1 yf1Var = this.o;
        if (yf1Var.H0 != this) {
            return;
        }
        w21.e();
        yf1Var.H0 = null;
    }
}
