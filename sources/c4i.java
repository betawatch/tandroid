// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class c4i {
    public static pi8 a(pi8 pi8Var, pi8 pi8Var2) {
        if (pi8Var != null) {
            xk4 xk4Var = pi8Var.a;
            if (pi8Var2 != null) {
                oi8 oi8Var = new oi8();
                for (int i = 0; i < xk4Var.a.size(); i++) {
                    if (pi8Var2.a(xk4Var.a(i))) {
                        oi8Var.a.c(xk4Var.a(i));
                    }
                }
                return oi8Var.b();
            }
        }
        return pi8.b;
    }

    public static void b(ti8 ti8Var, fy6 fy6Var) {
        int i = fy6Var.b;
        long j = fy6Var.c;
        xp5 xp5Var = fy6Var.a;
        if (i == -1) {
            if (ti8Var.m0(20)) {
                ti8Var.N0(xp5Var);
                return;
            } else {
                if (xp5Var.isEmpty()) {
                    return;
                }
                ti8Var.D0((pu6) xp5Var.get(0));
                return;
            }
        }
        if (ti8Var.m0(20)) {
            ti8Var.T(xp5Var, fy6Var.b, j);
        } else {
            if (xp5Var.isEmpty()) {
                return;
            }
            ti8Var.r((pu6) xp5Var.get(0), j);
        }
    }
}
