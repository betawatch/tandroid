// default package

import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp6 b;

    public /* synthetic */ tp6(yp6 yp6Var, byte b) {
        this.a = b;
        this.b = yp6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m55 m55Var;
        p55[] p55VarArr;
        byte b = this.a;
        yp6 yp6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (m55Var = yp6Var.X) != null) {
                    m55Var.c.d = 0L;
                    yp6Var.Y.c.d = 0L;
                    yp6Var.e0();
                    break;
                }
                break;
            case 1:
                bm.E2(yp6Var.U);
                break;
            case 2:
                yp6Var.q0();
                break;
            case 3:
                wa1.l0(yp6Var);
                break;
            case 4:
                yp6Var.r0();
                break;
            case 5:
                new es7(yp6Var, yp6Var.getParentActivity()).show();
                break;
            case 6:
                yp6Var.presentFragment(new wa1(zu2.j("needFinishFragment", false)));
                break;
            case 7:
                yp6Var.i0();
                break;
            case 8:
                yp6Var.j0(false);
                break;
            default:
                if (yp6Var.getParentActivity() != null && (p55VarArr = yp6Var.O) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (yp6Var.b.getWidth() - ((p55VarArr[5].getX() + yp6Var.J.getX()) + r0.getWidth()))) / bm.p;
                    um5 um5Var = new um5(yp6Var.getParentActivity(), 3);
                    yp6Var.U = um5Var;
                    um5Var.setTranslationY(bm.M(4.0f) + (-yp6Var.P));
                    yp6Var.U.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                    yp6Var.U.q(false);
                    yp6Var.U.j(true);
                    yp6Var.U.u(hi6.M0(2131743857, null));
                    yp6Var.U.o(1.0f, (-width) + 7.33f);
                    yp6Var.b.addView(yp6Var.U, h3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    um5 um5Var2 = yp6Var.U;
                    um5Var2.r0 = new tp6(yp6Var, (byte) 1);
                    um5Var2.d = 8000L;
                    um5Var2.w();
                    wm5.r.b();
                    break;
                }
                break;
        }
    }
}
