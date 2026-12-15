// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class q3f {
    public static void a(mob mobVar, int i, ew2 ew2Var) {
        long d = mobVar.d(i);
        List g = mobVar.g(d);
        if (g.isEmpty()) {
            return;
        }
        if (i == mobVar.h() - 1) {
            trb.a();
            return;
        }
        long d2 = mobVar.d(i + 1) - mobVar.d(i);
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
    public static void b(mob mobVar, vob vobVar, ew2 ew2Var) {
        int b;
        boolean z;
        int i;
        long j = vobVar.a;
        if (j == -9223372036854775807L) {
            b = 0;
        } else {
            b = mobVar.b(j);
            if (b == -1) {
                b = mobVar.h();
            }
            if (b > 0 && mobVar.d(b - 1) == j) {
                b--;
            }
        }
        if (j != -9223372036854775807L && b < mobVar.h()) {
            List g = mobVar.g(j);
            long d = mobVar.d(b);
            if (!g.isEmpty()) {
                long j2 = vobVar.a;
                if (j2 < d) {
                    ew2Var.accept(new k73(j2, d - j2, g));
                    z = true;
                    for (i = b; i < mobVar.h(); i++) {
                        a(mobVar, i, ew2Var);
                    }
                    if (vobVar.b) {
                        return;
                    }
                    if (z) {
                        b--;
                    }
                    for (int i2 = 0; i2 < b; i2++) {
                        a(mobVar, i2, ew2Var);
                    }
                    if (z) {
                        ew2Var.accept(new k73(mobVar.d(b), j - mobVar.d(b), mobVar.g(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < mobVar.h()) {
        }
        if (vobVar.b) {
        }
    }
}
