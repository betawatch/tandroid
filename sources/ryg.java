// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ryg {
    public static void a(dxb dxbVar, int i, ey2 ey2Var) {
        long u = dxbVar.u(i);
        List C = dxbVar.C(u);
        if (C.isEmpty()) {
            return;
        }
        if (i == dxbVar.Q() - 1) {
            ujd.a();
            return;
        }
        long u2 = dxbVar.u(i + 1) - dxbVar.u(i);
        if (u2 > 0) {
            ey2Var.accept(new h93(u, u2, C));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(dxb dxbVar, mxb mxbVar, ey2 ey2Var) {
        int d;
        boolean z;
        int i;
        long j = mxbVar.a;
        if (j == -9223372036854775807L) {
            d = 0;
        } else {
            d = dxbVar.d(j);
            if (d == -1) {
                d = dxbVar.Q();
            }
            if (d > 0 && dxbVar.u(d - 1) == j) {
                d--;
            }
        }
        if (j != -9223372036854775807L && d < dxbVar.Q()) {
            List C = dxbVar.C(j);
            long u = dxbVar.u(d);
            if (!C.isEmpty()) {
                long j2 = mxbVar.a;
                if (j2 < u) {
                    ey2Var.accept(new h93(j2, u - j2, C));
                    z = true;
                    for (i = d; i < dxbVar.Q(); i++) {
                        a(dxbVar, i, ey2Var);
                    }
                    if (mxbVar.b) {
                        return;
                    }
                    if (z) {
                        d--;
                    }
                    for (int i2 = 0; i2 < d; i2++) {
                        a(dxbVar, i2, ey2Var);
                    }
                    if (z) {
                        ey2Var.accept(new h93(dxbVar.u(d), j - dxbVar.u(d), dxbVar.C(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < dxbVar.Q()) {
        }
        if (mxbVar.b) {
        }
    }
}
