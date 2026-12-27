// default package

import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw6 b;

    public /* synthetic */ ew6(jw6 jw6Var, byte b) {
        this.a = b;
        this.b = jw6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        eb5 eb5Var;
        hb5[] hb5VarArr;
        byte b = this.a;
        jw6 jw6Var = this.b;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 31 && (eb5Var = jw6Var.a0) != null) {
                    eb5Var.c.d = 0L;
                    jw6Var.b0.c.d = 0L;
                    jw6Var.l0();
                    break;
                }
                break;
            case 1:
                an.F2(jw6Var.X);
                break;
            case 2:
                jw6Var.x0();
                break;
            case 3:
                fc1.s0(jw6Var);
                break;
            case 4:
                jw6Var.y0();
                break;
            case 5:
                new dz7(jw6Var, jw6Var.getParentActivity()).show();
                break;
            case 6:
                jw6Var.presentFragment(new fc1(rw2.m("needFinishFragment", false)));
                break;
            case 7:
                jw6Var.p0();
                break;
            case 8:
                jw6Var.q0(false);
                break;
            default:
                if (jw6Var.getParentActivity() != null && (hb5VarArr = jw6Var.R) != null) {
                    float width = ((r0.getWidth() / 2.0f) + (jw6Var.b.getWidth() - ((hb5VarArr[5].getX() + jw6Var.M.getX()) + r0.getWidth()))) / an.p;
                    ls5 ls5Var = new ls5(jw6Var.getParentActivity(), 3);
                    jw6Var.X = ls5Var;
                    ls5Var.setTranslationY(an.M(4.0f) + (-jw6Var.S));
                    jw6Var.X.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
                    jw6Var.X.r(false);
                    jw6Var.X.j(true);
                    jw6Var.X.v(oo6.M0(2131743750, null));
                    jw6Var.X.p(1.0f, (-width) + 7.33f);
                    jw6Var.b.addView(jw6Var.X, hyg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 72.0f));
                    ls5 ls5Var2 = jw6Var.X;
                    ls5Var2.u0 = new ew6(jw6Var, (byte) 1);
                    ls5Var2.d = 8000L;
                    ls5Var2.y();
                    ns5.r.b();
                    break;
                }
                break;
        }
    }
}
