// default package

import android.os.Build;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq6 b;

    public /* synthetic */ lq6(qq6 qq6Var, byte b) {
        this.a = b;
        this.b = qq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y55 y55Var;
        b65[] b65VarArr;
        byte b = this.a;
        qq6 qq6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (y55Var = qq6Var.X) != null) {
                    y55Var.c.d = 0L;
                    qq6Var.Y.c.d = 0L;
                    qq6Var.d0();
                    break;
                }
                break;
            case 1:
                bm.F2(qq6Var.U);
                break;
            case 2:
                qq6Var.q0();
                break;
            case 3:
                ta1.k0(qq6Var);
                break;
            case 4:
                qq6Var.r0();
                break;
            case 5:
                new jt7(qq6Var, qq6Var.getParentActivity()).show();
                break;
            case 6:
                qq6Var.presentFragment(new ta1(xu2.j("needFinishFragment", false)));
                break;
            case 7:
                qq6Var.h0();
                break;
            case 8:
                qq6Var.i0(false);
                break;
            default:
                if (qq6Var.getParentActivity() != null && (b65VarArr = qq6Var.O) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (qq6Var.b.getWidth() - ((b65VarArr[5].getX() + qq6Var.J.getX()) + r0.getWidth()))) / bm.p;
                    in5 in5Var = new in5(qq6Var.getParentActivity(), 3);
                    qq6Var.U = in5Var;
                    in5Var.setTranslationY(bm.M(4.0f) + (-qq6Var.P));
                    qq6Var.U.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                    qq6Var.U.q(false);
                    qq6Var.U.j(true);
                    qq6Var.U.u(wi6.M0(2131743778, null));
                    qq6Var.U.o(1.0f, (-width) + 7.33f);
                    qq6Var.b.addView(qq6Var.U, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    in5 in5Var2 = qq6Var.U;
                    in5Var2.r0 = new lq6(qq6Var, (byte) 1);
                    in5Var2.d = 8000L;
                    in5Var2.x();
                    kn5.r.b();
                    break;
                }
                break;
        }
    }
}
