// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ ko1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        e97 e97Var;
        e97 e97Var2;
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                return bw1Var.M9();
            case 1:
                bw1 bw1Var2 = this.b;
                byte b2 = bw1Var2.mc;
                if (b2 == 1 && (e97Var2 = bw1Var2.H5) != null) {
                    bw1Var2.k(e97Var2.f1(), 0, true, 0, true, 0);
                    return true;
                }
                if (bw1Var2.x5 == null || b2 != 2 || (e97Var = bw1Var2.F5) == null) {
                    return false;
                }
                bw1Var2.k(e97Var.f1(), 0, true, 0, true, 0);
                return true;
            default:
                e97 e97Var3 = bw1Var.v5;
                if (e97Var3 == null) {
                    return false;
                }
                if (!pl.g(e97Var3.T0)) {
                    return true;
                }
                new c41(n21.a(bw1Var.getParentActivity()), bw1Var.Da).k(false).j();
                return true;
        }
    }
}
