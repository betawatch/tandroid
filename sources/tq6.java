// default package

import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq6 b;

    public /* synthetic */ tq6(yq6 yq6Var, byte b) {
        this.a = b;
        this.b = yq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e75 e75Var;
        h75[] h75VarArr;
        byte b = this.a;
        yq6 yq6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (e75Var = yq6Var.a0) != null) {
                    e75Var.c.d = 0L;
                    yq6Var.b0.c.d = 0L;
                    yq6Var.l0();
                    break;
                }
                break;
            case 1:
                nm.F2(yq6Var.X);
                break;
            case 2:
                yq6Var.x0();
                break;
            case 3:
                ab1.s0(yq6Var);
                break;
            case 4:
                yq6Var.y0();
                break;
            case 5:
                new qt7(yq6Var, yq6Var.getParentActivity()).show();
                break;
            case 6:
                yq6Var.presentFragment(new ab1(eu2.m("needFinishFragment", false)));
                break;
            case 7:
                yq6Var.p0();
                break;
            case 8:
                yq6Var.q0(false);
                break;
            default:
                if (yq6Var.getParentActivity() != null && (h75VarArr = yq6Var.R) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (yq6Var.b.getWidth() - ((h75VarArr[5].getX() + yq6Var.M.getX()) + r0.getWidth()))) / nm.p;
                    an5 an5Var = new an5(yq6Var.getParentActivity(), 3);
                    yq6Var.X = an5Var;
                    an5Var.setTranslationY(nm.M(4.0f) + (-yq6Var.S));
                    yq6Var.X.setPadding(nm.M(7.33f), 0, nm.M(7.33f), 0);
                    yq6Var.X.r(false);
                    yq6Var.X.j(true);
                    yq6Var.X.v(fj6.M0(2131743716, null));
                    yq6Var.X.p(1.0f, (-width) + 7.33f);
                    yq6Var.b.addView(yq6Var.X, euh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    an5 an5Var2 = yq6Var.X;
                    an5Var2.u0 = new tq6(yq6Var, (byte) 1);
                    an5Var2.d = 8000L;
                    an5Var2.y();
                    cn5.r.b();
                    break;
                }
                break;
        }
    }
}
