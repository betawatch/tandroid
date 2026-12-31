// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oq1 extends o8 {
    public final /* synthetic */ c99 p;
    public final /* synthetic */ wu1 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq1(wu1 wu1Var, jg1 jg1Var, c99 c99Var) {
        super(jg1Var, -2, -2);
        this.q = wu1Var;
        this.p = c99Var;
    }

    @Override // o8
    public final void d(boolean z) {
        super.d(z);
        c99 c99Var = this.p;
        if (c99Var != null) {
            c99Var.a(z);
        }
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        wu1 wu1Var = this.q;
        if (wu1Var.p9 == this) {
            c41 c41Var = c41.x;
            c41 c41Var2 = wu1Var.G1;
            if (c41Var == c41Var2 && c41Var2 != null) {
                c41Var2.b();
                wu1Var.G1 = null;
            }
            wu1Var.p9 = null;
            wu1Var.u9 = null;
            wu1Var.t9 = null;
            wu1Var.G0.R = true;
            if (wu1Var.q9) {
                wu1Var.F6(false, true, 0.0f);
            } else {
                wu1Var.q9 = true;
            }
            xr1 xr1Var = wu1Var.e0;
            if (xr1Var == null || xr1Var.getEditField() == null) {
                return;
            }
            wu1Var.e0.getEditField().setAllowDrawCursor(true);
        }
    }
}
