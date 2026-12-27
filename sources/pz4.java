// default package

import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class pz4 {
    public static final oz4 a = oz4.a;

    public static oz4 a(xx4 xx4Var) {
        while (xx4Var != null) {
            if (xx4Var.t()) {
                xx4Var.p();
            }
            xx4Var = xx4Var.Q;
        }
        return a;
    }

    public static void b(fz4 fz4Var) {
        if (az4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(fz4Var.a.getClass().getName()), fz4Var);
        }
    }

    public static final void c(xx4 xx4Var, String str) {
        str.getClass();
        b(new fz4(xx4Var, "Attempting to reuse fragment " + xx4Var + " with previous ID " + str));
        a(xx4Var).getClass();
    }
}
