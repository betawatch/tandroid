// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tq1 extends m8 {
    public final /* synthetic */ x69 o;
    public final /* synthetic */ zv1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tq1(zv1 zv1Var, hg1 hg1Var, x69 x69Var) {
        super(hg1Var, -2, -2);
        this.p = zv1Var;
        this.o = x69Var;
    }

    @Override // m8
    public final void d(boolean z) {
        super.d(z);
        x69 x69Var = this.o;
        if (x69Var != null) {
            x69Var.a(z);
        }
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        zv1 zv1Var = this.p;
        if (zv1Var.h9 == this) {
            v31 v31Var = v31.x;
            v31 v31Var2 = zv1Var.C1;
            if (v31Var == v31Var2 && v31Var2 != null) {
                v31Var2.b();
                zv1Var.C1 = null;
            }
            zv1Var.h9 = null;
            zv1Var.m9 = null;
            zv1Var.l9 = null;
            zv1Var.C0.R = true;
            if (zv1Var.i9) {
                zv1Var.y6(false, true, 0.0f);
            } else {
                zv1Var.i9 = true;
            }
            ns1 ns1Var = zv1Var.a0;
            if (ns1Var == null || ns1Var.getEditField() == null) {
                return;
            }
            zv1Var.a0.getEditField().setAllowDrawCursor(true);
        }
    }
}
