// default package

import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mm6 b;

    public /* synthetic */ hm6(mm6 mm6Var, byte b) {
        this.a = b;
        this.b = mm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h25 h25Var;
        k25[] k25VarArr;
        byte b = this.a;
        mm6 mm6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (h25Var = mm6Var.X) != null) {
                    h25Var.c.d = 0L;
                    mm6Var.Y.c.d = 0L;
                    mm6Var.c0();
                    break;
                }
                break;
            case 1:
                mm6Var.o0();
                break;
            case 2:
                w91.j0(mm6Var);
                break;
            case 3:
                mm6Var.p0();
                break;
            case 4:
                new ep7(mm6Var, mm6Var.getParentActivity()).show();
                break;
            case 5:
                mm6Var.presentFragment(new w91(et2.l("needFinishFragment", false)));
                break;
            case 6:
                mm6Var.g0();
                break;
            case 7:
                mm6Var.h0(false);
                break;
            case 8:
                if (mm6Var.getParentActivity() != null && (k25VarArr = mm6Var.O) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (mm6Var.b.getWidth() - ((k25VarArr[5].getX() + mm6Var.J.getX()) + r0.getWidth()))) / gl.p;
                    lj5 lj5Var = new lj5(mm6Var.getParentActivity(), 3);
                    mm6Var.U = lj5Var;
                    lj5Var.setTranslationY(gl.M(4.0f) + (-mm6Var.P));
                    mm6Var.U.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
                    mm6Var.U.q(false);
                    mm6Var.U.j(true);
                    mm6Var.U.u(ve6.M0(2131743946, null));
                    mm6Var.U.o(1.0f, (-width) + 7.33f);
                    mm6Var.b.addView(mm6Var.U, uxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    lj5 lj5Var2 = mm6Var.U;
                    lj5Var2.r0 = new hm6(mm6Var, (byte) 9);
                    lj5Var2.d = 8000L;
                    lj5Var2.w();
                    nj5.r.b();
                    break;
                }
                break;
            default:
                gl.C2(mm6Var.U);
                break;
        }
    }
}
