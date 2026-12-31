// default package

import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hn6 b;

    public /* synthetic */ cn6(hn6 hn6Var, byte b) {
        this.a = b;
        this.b = hn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k45 k45Var;
        n45[] n45VarArr;
        byte b = this.a;
        hn6 hn6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (k45Var = hn6Var.a0) != null) {
                    k45Var.c.d = 0L;
                    hn6Var.b0.c.d = 0L;
                    hn6Var.k0();
                    break;
                }
                break;
            case 1:
                pm.F2(hn6Var.X);
                break;
            case 2:
                hn6Var.w0();
                break;
            case 3:
                la1.r0(hn6Var);
                break;
            case 4:
                hn6Var.x0();
                break;
            case 5:
                new kp7(hn6Var, hn6Var.getParentActivity()).show();
                break;
            case 6:
                hn6Var.presentFragment(new la1(os2.m("needFinishFragment", false)));
                break;
            case 7:
                hn6Var.o0();
                break;
            case 8:
                hn6Var.p0(false);
                break;
            default:
                if (hn6Var.getParentActivity() != null && (n45VarArr = hn6Var.R) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (hn6Var.b.getWidth() - ((n45VarArr[5].getX() + hn6Var.M.getX()) + r0.getWidth()))) / pm.p;
                    wj5 wj5Var = new wj5(hn6Var.getParentActivity(), 3);
                    hn6Var.X = wj5Var;
                    wj5Var.setTranslationY(pm.M(4.0f) + (-hn6Var.S));
                    hn6Var.X.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                    hn6Var.X.r(false);
                    hn6Var.X.j(true);
                    hn6Var.X.v(rf6.M0(2131743714, null));
                    hn6Var.X.p(1.0f, (-width) + 7.33f);
                    hn6Var.b.addView(hn6Var.X, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    wj5 wj5Var2 = hn6Var.X;
                    wj5Var2.u0 = new cn6(hn6Var, (byte) 1);
                    wj5Var2.d = 8000L;
                    wj5Var2.y();
                    yj5.r.b();
                    break;
                }
                break;
        }
    }
}
