// default package

import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qn6 b;

    public /* synthetic */ ln6(qn6 qn6Var, byte b) {
        this.a = b;
        this.b = qn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k35 k35Var;
        n35[] n35VarArr;
        byte b = this.a;
        qn6 qn6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (k35Var = qn6Var.X) != null) {
                    k35Var.c.d = 0L;
                    qn6Var.Y.c.d = 0L;
                    qn6Var.d0();
                    break;
                }
                break;
            case 1:
                pl.D2(qn6Var.U);
                break;
            case 2:
                qn6Var.p0();
                break;
            case 3:
                ja1.k0(qn6Var);
                break;
            case 4:
                qn6Var.q0();
                break;
            case 5:
                new eq7(qn6Var, qn6Var.getParentActivity()).show();
                break;
            case 6:
                qn6Var.presentFragment(new ja1(zt2.l("needFinishFragment", false)));
                break;
            case 7:
                qn6Var.h0();
                break;
            case 8:
                qn6Var.i0(false);
                break;
            default:
                if (qn6Var.getParentActivity() != null && (n35VarArr = qn6Var.O) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (qn6Var.b.getWidth() - ((n35VarArr[5].getX() + qn6Var.J.getX()) + r0.getWidth()))) / pl.p;
                    ok5 ok5Var = new ok5(qn6Var.getParentActivity(), 3);
                    qn6Var.U = ok5Var;
                    ok5Var.setTranslationY(pl.M(4.0f) + (-qn6Var.P));
                    qn6Var.U.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
                    qn6Var.U.q(false);
                    qn6Var.U.j(true);
                    qn6Var.U.u(ag6.M0(2131743895, null));
                    qn6Var.U.o(1.0f, (-width) + 7.33f);
                    qn6Var.b.addView(qn6Var.U, j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    ok5 ok5Var2 = qn6Var.U;
                    ok5Var2.r0 = new ln6(qn6Var, (byte) 1);
                    ok5Var2.d = 8000L;
                    ok5Var2.w();
                    qk5.r.b();
                    break;
                }
                break;
        }
    }
}
