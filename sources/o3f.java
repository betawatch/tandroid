// default package

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class o3f {
    public static void a(job jobVar, int i, ew2 ew2Var) {
        long d = jobVar.d(i);
        List g = jobVar.g(d);
        if (g.isEmpty()) {
            return;
        }
        if (i == jobVar.h() - 1) {
            prb.a();
            return;
        }
        long d2 = jobVar.d(i + 1) - jobVar.d(i);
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
    public static void b(job jobVar, sob sobVar, ew2 ew2Var) {
        int b;
        boolean z;
        int i;
        long j = sobVar.a;
        if (j == -9223372036854775807L) {
            b = 0;
        } else {
            b = jobVar.b(j);
            if (b == -1) {
                b = jobVar.h();
            }
            if (b > 0 && jobVar.d(b - 1) == j) {
                b--;
            }
        }
        if (j != -9223372036854775807L && b < jobVar.h()) {
            List g = jobVar.g(j);
            long d = jobVar.d(b);
            if (!g.isEmpty()) {
                long j2 = sobVar.a;
                if (j2 < d) {
                    ew2Var.accept(new k73(j2, d - j2, g));
                    z = true;
                    for (i = b; i < jobVar.h(); i++) {
                        a(jobVar, i, ew2Var);
                    }
                    if (sobVar.b) {
                        return;
                    }
                    if (z) {
                        b--;
                    }
                    for (int i2 = 0; i2 < b; i2++) {
                        a(jobVar, i2, ew2Var);
                    }
                    if (z) {
                        ew2Var.accept(new k73(jobVar.d(b), j - jobVar.d(b), jobVar.g(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < jobVar.h()) {
        }
        if (sobVar.b) {
        }
    }
}
