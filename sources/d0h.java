// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class d0h {
    public static void a(jyb jybVar, int i, fy2 fy2Var) {
        long u = jybVar.u(i);
        List C = jybVar.C(u);
        if (C.isEmpty()) {
            return;
        }
        if (i == jybVar.Q() - 1) {
            dld.a();
            return;
        }
        long u2 = jybVar.u(i + 1) - jybVar.u(i);
        if (u2 > 0) {
            fy2Var.accept(new i93(u, u2, C));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(jyb jybVar, tyb tybVar, fy2 fy2Var) {
        int d;
        boolean z;
        int i;
        long j = tybVar.a;
        if (j == -9223372036854775807L) {
            d = 0;
        } else {
            d = jybVar.d(j);
            if (d == -1) {
                d = jybVar.Q();
            }
            if (d > 0 && jybVar.u(d - 1) == j) {
                d--;
            }
        }
        if (j != -9223372036854775807L && d < jybVar.Q()) {
            List C = jybVar.C(j);
            long u = jybVar.u(d);
            if (!C.isEmpty()) {
                long j2 = tybVar.a;
                if (j2 < u) {
                    fy2Var.accept(new i93(j2, u - j2, C));
                    z = true;
                    for (i = d; i < jybVar.Q(); i++) {
                        a(jybVar, i, fy2Var);
                    }
                    if (tybVar.b) {
                        return;
                    }
                    if (z) {
                        d--;
                    }
                    for (int i2 = 0; i2 < d; i2++) {
                        a(jybVar, i2, fy2Var);
                    }
                    if (z) {
                        fy2Var.accept(new i93(jybVar.u(d), j - jybVar.u(d), jybVar.C(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < jybVar.Q()) {
        }
        if (tybVar.b) {
        }
    }
}
