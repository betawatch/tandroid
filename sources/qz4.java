// default package

import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class qz4 {
    public static final pz4 a = pz4.a;

    public static pz4 a(yx4 yx4Var) {
        while (yx4Var != null) {
            if (yx4Var.t()) {
                yx4Var.p();
            }
            yx4Var = yx4Var.Q;
        }
        return a;
    }

    public static void b(gz4 gz4Var) {
        if (bz4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(gz4Var.a.getClass().getName()), gz4Var);
        }
    }

    public static final void c(yx4 yx4Var, String str) {
        str.getClass();
        b(new gz4(yx4Var, "Attempting to reuse fragment " + yx4Var + " with previous ID " + str));
        a(yx4Var).getClass();
    }
}
