// default package

import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw6 b;

    public /* synthetic */ nw6(sw6 sw6Var, byte b) {
        this.a = b;
        this.b = sw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lb5 lb5Var;
        ob5[] ob5VarArr;
        byte b = this.a;
        sw6 sw6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (lb5Var = sw6Var.a0) != null) {
                    lb5Var.c.d = 0L;
                    sw6Var.b0.c.d = 0L;
                    sw6Var.k0();
                    break;
                }
                break;
            case 1:
                cn.F2(sw6Var.X);
                break;
            case 2:
                sw6Var.x0();
                break;
            case 3:
                mc1.r0(sw6Var);
                break;
            case 4:
                sw6Var.y0();
                break;
            case 5:
                new vz7(sw6Var, sw6Var.getParentActivity()).show();
                break;
            case 6:
                sw6Var.presentFragment(new mc1(ax2.m("needFinishFragment", false)));
                break;
            case 7:
                sw6Var.o0();
                break;
            case 8:
                sw6Var.p0(false);
                break;
            default:
                if (sw6Var.getParentActivity() != null && (ob5VarArr = sw6Var.R) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (sw6Var.b.getWidth() - ((ob5VarArr[5].getX() + sw6Var.M.getX()) + r0.getWidth()))) / cn.p;
                    ws5 ws5Var = new ws5(sw6Var.getParentActivity(), 3);
                    sw6Var.X = ws5Var;
                    ws5Var.setTranslationY(cn.M(4.0f) + (-sw6Var.S));
                    sw6Var.X.setPadding(cn.M(7.33f), 0, cn.M(7.33f), 0);
                    sw6Var.X.r(false);
                    sw6Var.X.j(true);
                    sw6Var.X.v(xo6.M0(2131743747, null));
                    sw6Var.X.p(1.0f, (-width) + 7.33f);
                    sw6Var.b.addView(sw6Var.X, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    ws5 ws5Var2 = sw6Var.X;
                    ws5Var2.u0 = new nw6(sw6Var, (byte) 1);
                    ws5Var2.d = 8000L;
                    ws5Var2.y();
                    ys5.r.b();
                    break;
                }
                break;
        }
    }
}
