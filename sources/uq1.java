// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class uq1 extends m8 {
    public final /* synthetic */ r99 o;
    public final /* synthetic */ bw1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq1(bw1 bw1Var, ig1 ig1Var, r99 r99Var) {
        super(ig1Var, -2, -2);
        this.p = bw1Var;
        this.o = r99Var;
    }

    @Override // m8
    public final void d(boolean z) {
        super.d(z);
        r99 r99Var = this.o;
        if (r99Var != null) {
            r99Var.a(z);
        }
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        bw1 bw1Var = this.p;
        if (bw1Var.i9 == this) {
            t31 t31Var = t31.x;
            t31 t31Var2 = bw1Var.C1;
            if (t31Var == t31Var2 && t31Var2 != null) {
                t31Var2.b();
                bw1Var.C1 = null;
            }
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
