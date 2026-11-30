// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
