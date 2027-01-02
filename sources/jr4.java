// default package

import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jr4 {
    public static final ir4 a = ir4.a;

    public static ir4 a(sp4 sp4Var) {
        while (sp4Var != null) {
            if (sp4Var.t()) {
                sp4Var.p();
            }
            sp4Var = sp4Var.Q;
        }
        return a;
    }

    public static void b(zq4 zq4Var) {
        if (uq4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(zq4Var.a.getClass().getName()), zq4Var);
        }
    }

    public static final void c(sp4 sp4Var, String str) {
        str.getClass();
        b(new zq4(sp4Var, "Attempting to reuse fragment " + sp4Var + " with previous ID " + str));
        a(sp4Var).getClass();
    }
}
