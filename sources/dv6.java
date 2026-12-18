// default package

import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iv6 b;

    public /* synthetic */ dv6(iv6 iv6Var, byte b) {
        this.a = b;
        this.b = iv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ca5 ca5Var;
        fa5[] fa5VarArr;
        byte b = this.a;
        iv6 iv6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (ca5Var = iv6Var.a0) != null) {
                    ca5Var.c.d = 0L;
                    iv6Var.b0.c.d = 0L;
                    iv6Var.k0();
                    break;
                }
                break;
            case 1:
                cm.E2(iv6Var.X);
                break;
            case 2:
                iv6Var.w0();
                break;
            case 3:
                nb1.r0(iv6Var);
                break;
            case 4:
                iv6Var.x0();
                break;
            case 5:
                new jy7(iv6Var, iv6Var.getParentActivity()).show();
                break;
            case 6:
                iv6Var.presentFragment(new nb1(xv2.m("needFinishFragment", false)));
                break;
            case 7:
                iv6Var.o0();
                break;
            case 8:
                iv6Var.p0(false);
                break;
            default:
                if (iv6Var.getParentActivity() != null && (fa5VarArr = iv6Var.R) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (iv6Var.b.getWidth() - ((fa5VarArr[5].getX() + iv6Var.M.getX()) + r0.getWidth()))) / cm.p;
                    pr5 pr5Var = new pr5(iv6Var.getParentActivity(), 3);
                    iv6Var.X = pr5Var;
                    pr5Var.setTranslationY(cm.M(4.0f) + (-iv6Var.S));
                    iv6Var.X.setPadding(cm.M(7.33f), 0, cm.M(7.33f), 0);
                    iv6Var.X.r(false);
                    iv6Var.X.j(true);
                    iv6Var.X.v(on6.M0(2131743821, null));
                    iv6Var.X.p(1.0f, (-width) + 7.33f);
                    iv6Var.b.addView(iv6Var.X, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    pr5 pr5Var2 = iv6Var.X;
                    pr5Var2.u0 = new dv6(iv6Var, (byte) 1);
                    pr5Var2.d = 8000L;
                    pr5Var2.x();
                    rr5.r.b();
                    break;
                }
                break;
        }
    }
}
