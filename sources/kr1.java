// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class kr1 extends o8 {
    public final /* synthetic */ zv1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr1(zv1 zv1Var, ir1 ir1Var) {
        super(ir1Var, -2, -2);
        this.p = zv1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        zv1 zv1Var = this.p;
        if (zv1Var.k9 == this) {
            zv1Var.k9 = null;
            zv1Var.p9 = null;
            zv1Var.o9 = null;
            zv1Var.D0.R = true;
            if (zv1Var.l9) {
                zv1Var.x6(false, true, 0.0f);
            } else {
                zv1Var.l9 = true;
            }
            ps1 ps1Var = zv1Var.b0;
            if (ps1Var == null || ps1Var.getEditField() == null) {
                return;
            }
            zv1Var.b0.getEditField().setAllowDrawCursor(true);
        }
    }
}
