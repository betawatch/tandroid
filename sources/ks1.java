// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ks1 extends o8 {
    public final /* synthetic */ zw1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks1(zw1 zw1Var, is1 is1Var) {
        super(is1Var, -2, -2);
        this.p = zw1Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        zw1 zw1Var = this.p;
        if (zw1Var.m9 == this) {
            zw1Var.m9 = null;
            zw1Var.r9 = null;
            zw1Var.q9 = null;
            zw1Var.F0.R = true;
            if (zw1Var.n9) {
                zw1Var.E6(false, true, 0.0f);
            } else {
                zw1Var.n9 = true;
            }
            ot1 ot1Var = zw1Var.d0;
            if (ot1Var == null || ot1Var.getEditField() == null) {
                return;
            }
            zw1Var.d0.getEditField().setAllowDrawCursor(true);
        }
    }
}
