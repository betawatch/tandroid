// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jr1 extends m8 {
    public final /* synthetic */ bw1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr1(bw1 bw1Var, hr1 hr1Var) {
        super(hr1Var, -2, -2);
        this.o = bw1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        bw1 bw1Var = this.o;
        if (bw1Var.i9 == this) {
            bw1Var.i9 = null;
            bw1Var.n9 = null;
            bw1Var.m9 = null;
            bw1Var.C0.R = true;
            if (bw1Var.j9) {
                bw1Var.y6(false, true, 0.0f);
            } else {
                bw1Var.j9 = true;
            }
            ns1 ns1Var = bw1Var.a0;
            if (ns1Var == null || ns1Var.getEditField() == null) {
                return;
            }
            bw1Var.a0.getEditField().setAllowDrawCursor(true);
        }
    }
}
