// default package

import android.util.Log;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class rv4 {
    public static final qv4 a = qv4.a;

    public static qv4 a(au4 au4Var) {
        while (au4Var != null) {
            if (au4Var.t()) {
                au4Var.p();
            }
            au4Var = au4Var.Q;
        }
        return a;
    }

    public static void b(hv4 hv4Var) {
        if (cv4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(hv4Var.a.getClass().getName()), hv4Var);
        }
    }

    public static final void c(au4 au4Var, String str) {
        str.getClass();
        b(new hv4(au4Var, "Attempting to reuse fragment " + au4Var + " with previous ID " + str));
        a(au4Var).getClass();
    }
}
