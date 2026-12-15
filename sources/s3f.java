// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class s3f {
    public static void a(oob oobVar, int i, ew2 ew2Var) {
        long d = oobVar.d(i);
        List g = oobVar.g(d);
        if (g.isEmpty()) {
            return;
        }
        if (i == oobVar.h() - 1) {
            vrb.a();
            return;
        }
        long d2 = oobVar.d(i + 1) - oobVar.d(i);
        if (d2 > 0) {
            ew2Var.accept(new k73(d, d2, g));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(oob oobVar, xob xobVar, ew2 ew2Var) {
        int b;
        boolean z;
        int i;
        long j = xobVar.a;
        if (j == -9223372036854775807L) {
            b = 0;
        } else {
            b = oobVar.b(j);
            if (b == -1) {
                b = oobVar.h();
            }
            if (b > 0 && oobVar.d(b - 1) == j) {
                b--;
            }
        }
        if (j != -9223372036854775807L && b < oobVar.h()) {
            List g = oobVar.g(j);
            long d = oobVar.d(b);
            if (!g.isEmpty()) {
                long j2 = xobVar.a;
                if (j2 < d) {
                    ew2Var.accept(new k73(j2, d - j2, g));
                    z = true;
                    for (i = b; i < oobVar.h(); i++) {
                        a(oobVar, i, ew2Var);
                    }
                    if (xobVar.b) {
                        return;
                    }
                    if (z) {
                        b--;
                    }
                    for (int i2 = 0; i2 < b; i2++) {
                        a(oobVar, i2, ew2Var);
                    }
                    if (z) {
                        ew2Var.accept(new k73(oobVar.d(b), j - oobVar.d(b), oobVar.g(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < oobVar.h()) {
        }
        if (xobVar.b) {
        }
    }
}
