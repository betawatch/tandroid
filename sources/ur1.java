// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ur1 extends o8 {
    public final /* synthetic */ kw1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur1(kw1 kw1Var, sr1 sr1Var) {
        super(sr1Var, -2, -2);
        this.p = kw1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        kw1 kw1Var = this.p;
        if (kw1Var.i9 == this) {
            kw1Var.i9 = null;
            kw1Var.n9 = null;
            kw1Var.m9 = null;
            kw1Var.C0.R = true;
            if (kw1Var.j9) {
                kw1Var.y6(false, true, 0.0f);
            } else {
                kw1Var.j9 = true;
            }
            ys1 ys1Var = kw1Var.a0;
            if (ys1Var == null || ys1Var.getEditField() == null) {
                return;
            }
            kw1Var.a0.getEditField().setAllowDrawCursor(true);
        }
    }
}
