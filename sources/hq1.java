// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hq1 extends m8 {
    public final /* synthetic */ y89 o;
    public final /* synthetic */ ov1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq1(ov1 ov1Var, vf1 vf1Var, y89 y89Var) {
        super(vf1Var, -2, -2);
        this.p = ov1Var;
        this.o = y89Var;
    }

    @Override // m8
    public final void d(boolean z) {
        super.d(z);
        y89 y89Var = this.o;
        if (y89Var != null) {
            y89Var.a(z);
        }
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ov1 ov1Var = this.p;
        if (ov1Var.i9 == this) {
            h31 h31Var = h31.x;
            h31 h31Var2 = ov1Var.C1;
            if (h31Var == h31Var2 && h31Var2 != null) {
                h31Var2.b();
                ov1Var.C1 = null;
            }
            ov1Var.i9 = null;
            ov1Var.n9 = null;
            ov1Var.m9 = null;
            ov1Var.C0.R = true;
            if (ov1Var.j9) {
                ov1Var.x6(false, true, 0.0f);
            } else {
                ov1Var.j9 = true;
            }
            as1 as1Var = ov1Var.a0;
            if (as1Var == null || as1Var.getEditField() == null) {
                return;
            }
            ov1Var.a0.getEditField().setAllowDrawCursor(true);
        }
    }
}
