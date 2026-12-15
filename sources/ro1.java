// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ ro1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ab7 ab7Var;
        ab7 ab7Var2;
        byte b = this.a;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                return gw1Var.J9();
            case 1:
                gw1 gw1Var2 = this.b;
                byte b2 = gw1Var2.pc;
                if (b2 == 1 && (ab7Var2 = gw1Var2.H5) != null) {
                    gw1Var2.k(ab7Var2.f1(), 0, true, 0, true, 0);
                    return true;
                }
                if (gw1Var2.x5 == null || b2 != 2 || (ab7Var = gw1Var2.F5) == null) {
                    return false;
                }
                gw1Var2.k(ab7Var.f1(), 0, true, 0, true, 0);
                return true;
            default:
                ab7 ab7Var3 = gw1Var.v5;
                if (ab7Var3 == null) {
                    return false;
                }
                if (!bm.g(ab7Var3.T0)) {
                    return true;
                }
                new m41(x21.a(gw1Var.getParentActivity()), gw1Var.Ga).k(false).j();
                return true;
        }
    }
}
