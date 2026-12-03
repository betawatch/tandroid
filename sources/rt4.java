// default package

import android.util.Log;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class rt4 {
    public static final qt4 a = qt4.a;

    public static qt4 a(zr4 zr4Var) {
        while (zr4Var != null) {
            if (zr4Var.t()) {
                zr4Var.p();
            }
            zr4Var = zr4Var.N;
        }
        return a;
    }

    public static void b(ht4 ht4Var) {
        if (ct4.K(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(ht4Var.a.getClass().getName()), ht4Var);
        }
    }

    public static final void c(zr4 zr4Var, String str) {
        str.getClass();
        b(new ht4(zr4Var, "Attempting to reuse fragment " + zr4Var + " with previous ID " + str));
        a(zr4Var).getClass();
    }
}
