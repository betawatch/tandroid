// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to1 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ to1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        xa7 xa7Var;
        xa7 xa7Var2;
        byte b = this.a;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                return yv1Var.X9();
            case 1:
                yv1 yv1Var2 = this.b;
                byte b2 = yv1Var2.wc;
                if (b2 == 1 && (xa7Var2 = yv1Var2.M5) != null) {
                    yv1Var2.l(xa7Var2.j1(), 0, true, 0, true, 0);
                    return true;
                }
                if (yv1Var2.C5 == null || b2 != 2 || (xa7Var = yv1Var2.K5) == null) {
                    return false;
                }
                yv1Var2.l(xa7Var.j1(), 0, true, 0, true, 0);
                return true;
            default:
                xa7 xa7Var3 = yv1Var.A5;
                if (xa7Var3 == null) {
                    return false;
                }
                if (!nm.g(xa7Var3.T0)) {
                    return true;
                }
                new u41(h31.a(yv1Var.getParentActivity()), yv1Var.Na).k(false).j();
                return true;
        }
    }
}
