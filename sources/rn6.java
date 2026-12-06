// default package

import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wn6 b;

    public /* synthetic */ rn6(wn6 wn6Var, byte b) {
        this.a = b;
        this.b = wn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q35 q35Var;
        t35[] t35VarArr;
        byte b = this.a;
        wn6 wn6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (q35Var = wn6Var.X) != null) {
                    q35Var.c.d = 0L;
                    wn6Var.Y.c.d = 0L;
                    wn6Var.d0();
                    break;
                }
                break;
            case 1:
                ul.D2(wn6Var.U);
                break;
            case 2:
                wn6Var.p0();
                break;
            case 3:
                oa1.k0(wn6Var);
                break;
            case 4:
                wn6Var.q0();
                break;
            case 5:
                new kq7(wn6Var, wn6Var.getParentActivity()).show();
                break;
            case 6:
                wn6Var.presentFragment(new oa1(gu2.k("needFinishFragment", false)));
                break;
            case 7:
                wn6Var.h0();
                break;
            case 8:
                wn6Var.i0(false);
                break;
            default:
                if (wn6Var.getParentActivity() != null && (t35VarArr = wn6Var.O) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (wn6Var.b.getWidth() - ((t35VarArr[5].getX() + wn6Var.J.getX()) + r0.getWidth()))) / ul.p;
                    uk5 uk5Var = new uk5(wn6Var.getParentActivity(), 3);
                    wn6Var.U = uk5Var;
                    uk5Var.setTranslationY(ul.M(4.0f) + (-wn6Var.P));
                    wn6Var.U.setPadding(ul.M(7.33f), 0, ul.M(7.33f), 0);
                    wn6Var.U.q(false);
                    wn6Var.U.j(true);
                    wn6Var.U.u(fg6.M0(2131743896, null));
                    wn6Var.U.o(1.0f, (-width) + 7.33f);
                    wn6Var.b.addView(wn6Var.U, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    uk5 uk5Var2 = wn6Var.U;
                    uk5Var2.r0 = new rn6(wn6Var, (byte) 1);
                    uk5Var2.d = 8000L;
                    uk5Var2.w();
                    wk5.r.b();
                    break;
                }
                break;
        }
    }
}
