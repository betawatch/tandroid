// default package

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class r0f {
    public static void a(rlb rlbVar, int i, kv2 kv2Var) {
        long k = rlbVar.k(i);
        List p = rlbVar.p(k);
        if (p.isEmpty()) {
            return;
        }
        if (i == rlbVar.y() - 1) {
            xob.b();
            return;
        }
        long k2 = rlbVar.k(i + 1) - rlbVar.k(i);
        if (k2 > 0) {
            kv2Var.accept(new o63(k, k2, p));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(rlb rlbVar, amb ambVar, kv2 kv2Var) {
        int h;
        boolean z;
        int i;
        long j = ambVar.a;
        if (j == -9223372036854775807L) {
            h = 0;
        } else {
            h = rlbVar.h(j);
            if (h == -1) {
                h = rlbVar.y();
            }
            if (h > 0 && rlbVar.k(h - 1) == j) {
                h--;
            }
        }
        if (j != -9223372036854775807L && h < rlbVar.y()) {
            List p = rlbVar.p(j);
            long k = rlbVar.k(h);
            if (!p.isEmpty()) {
                long j2 = ambVar.a;
                if (j2 < k) {
                    kv2Var.accept(new o63(j2, k - j2, p));
                    z = true;
                    for (i = h; i < rlbVar.y(); i++) {
                        a(rlbVar, i, kv2Var);
                    }
                    if (ambVar.b) {
                        return;
                    }
                    if (z) {
                        h--;
                    }
                    for (int i2 = 0; i2 < h; i2++) {
                        a(rlbVar, i2, kv2Var);
                    }
                    if (z) {
                        kv2Var.accept(new o63(rlbVar.k(h), j - rlbVar.k(h), rlbVar.p(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < rlbVar.y()) {
        }
        if (ambVar.b) {
        }
    }
}
