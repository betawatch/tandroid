// default package

import android.util.Log;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class hu4 {
    public static final gu4 a = gu4.a;

    public static gu4 a(os4 os4Var) {
        while (os4Var != null) {
            if (os4Var.t()) {
                os4Var.p();
            }
            os4Var = os4Var.N;
        }
        return a;
    }

    public static void b(xt4 xt4Var) {
        if (st4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(xt4Var.a.getClass().getName()), xt4Var);
        }
    }

    public static final void c(os4 os4Var, String str) {
        str.getClass();
        b(new xt4(os4Var, "Attempting to reuse fragment " + os4Var + " with previous ID " + str));
        a(os4Var).getClass();
    }
}
