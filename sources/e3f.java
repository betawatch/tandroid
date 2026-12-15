// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class e3f {
    public static void a(cob cobVar, int i, ew2 ew2Var) {
        long d = cobVar.d(i);
        List g = cobVar.g(d);
        if (g.isEmpty()) {
            return;
        }
        if (i == cobVar.h() - 1) {
            irb.a();
            return;
        }
        long d2 = cobVar.d(i + 1) - cobVar.d(i);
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
    public static void b(cob cobVar, lob lobVar, ew2 ew2Var) {
        int b;
        boolean z;
        int i;
        long j = lobVar.a;
        if (j == -9223372036854775807L) {
            b = 0;
        } else {
            b = cobVar.b(j);
            if (b == -1) {
                b = cobVar.h();
            }
            if (b > 0 && cobVar.d(b - 1) == j) {
                b--;
            }
        }
        if (j != -9223372036854775807L && b < cobVar.h()) {
            List g = cobVar.g(j);
            long d = cobVar.d(b);
            if (!g.isEmpty()) {
                long j2 = lobVar.a;
                if (j2 < d) {
                    ew2Var.accept(new k73(j2, d - j2, g));
                    z = true;
                    for (i = b; i < cobVar.h(); i++) {
                        a(cobVar, i, ew2Var);
                    }
                    if (lobVar.b) {
                        return;
                    }
                    if (z) {
                        b--;
                    }
                    for (int i2 = 0; i2 < b; i2++) {
                        a(cobVar, i2, ew2Var);
                    }
                    if (z) {
                        ew2Var.accept(new k73(cobVar.d(b), j - cobVar.d(b), cobVar.g(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < cobVar.h()) {
        }
        if (lobVar.b) {
        }
    }
}
