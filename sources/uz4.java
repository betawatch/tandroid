// default package

import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class uz4 {
    public static final tz4 a = tz4.a;

    public static tz4 a(cy4 cy4Var) {
        while (cy4Var != null) {
            if (cy4Var.t()) {
                cy4Var.p();
            }
            cy4Var = cy4Var.Q;
        }
        return a;
    }

    public static void b(kz4 kz4Var) {
        if (fz4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(kz4Var.a.getClass().getName()), kz4Var);
        }
    }

    public static final void c(cy4 cy4Var, String str) {
        str.getClass();
        b(new kz4(cy4Var, "Attempting to reuse fragment " + cy4Var + " with previous ID " + str));
        a(cy4Var).getClass();
    }
}
