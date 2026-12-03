// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ so1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        s87 s87Var;
        s87 s87Var2;
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                return bw1Var.M9();
            case 1:
                bw1 bw1Var2 = this.b;
                byte b2 = bw1Var2.hc;
                if (b2 == 1 && (s87Var2 = bw1Var2.H5) != null) {
                    bw1Var2.k(s87Var2.e1(), 0, true, 0, true, 0);
                    return true;
                }
                if (bw1Var2.x5 == null || b2 != 2 || (s87Var = bw1Var2.F5) == null) {
                    return false;
                }
                bw1Var2.k(s87Var.e1(), 0, true, 0, true, 0);
                return true;
            default:
                s87 s87Var3 = bw1Var.v5;
                if (s87Var3 == null) {
                    return false;
                }
                if (!ol.g(s87Var3.T0)) {
                    return true;
                }
                new b41(m21.a(bw1Var.getParentActivity()), bw1Var.Da).k(false).j();
                return true;
        }
    }
}
