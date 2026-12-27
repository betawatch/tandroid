// default package

import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lw6 b;

    public /* synthetic */ gw6(lw6 lw6Var, byte b) {
        this.a = b;
        this.b = lw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fb5 fb5Var;
        ib5[] ib5VarArr;
        byte b = this.a;
        lw6 lw6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (fb5Var = lw6Var.a0) != null) {
                    fb5Var.c.d = 0L;
                    lw6Var.b0.c.d = 0L;
                    lw6Var.l0();
                    break;
                }
                break;
            case 1:
                an.F2(lw6Var.X);
                break;
            case 2:
                lw6Var.x0();
                break;
            case 3:
                gc1.s0(lw6Var);
                break;
            case 4:
                lw6Var.y0();
                break;
            case 5:
                new rz7(lw6Var, lw6Var.getParentActivity()).show();
                break;
            case 6:
                lw6Var.presentFragment(new gc1(sw2.m("needFinishFragment", false)));
                break;
            case 7:
                lw6Var.p0();
                break;
            case 8:
                lw6Var.q0(false);
                break;
            default:
                if (lw6Var.getParentActivity() != null && (ib5VarArr = lw6Var.R) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (lw6Var.b.getWidth() - ((ib5VarArr[5].getX() + lw6Var.M.getX()) + r0.getWidth()))) / an.p;
                    ns5 ns5Var = new ns5(lw6Var.getParentActivity(), 3);
                    lw6Var.X = ns5Var;
                    ns5Var.setTranslationY(an.M(4.0f) + (-lw6Var.S));
                    lw6Var.X.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                    lw6Var.X.r(false);
                    lw6Var.X.j(true);
                    lw6Var.X.v(qo6.M0(2131743750, null));
                    lw6Var.X.p(1.0f, (-width) + 7.33f);
                    lw6Var.b.addView(lw6Var.X, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    ns5 ns5Var2 = lw6Var.X;
                    ns5Var2.u0 = new gw6(lw6Var, (byte) 1);
                    ns5Var2.d = 8000L;
                    ns5Var2.y();
                    ps5.r.b();
                    break;
                }
                break;
        }
    }
}
