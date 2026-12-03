// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class aze {
    public static void a(dkb dkbVar, int i, kv2 kv2Var) {
        long d = dkbVar.d(i);
        List f = dkbVar.f(d);
        if (f.isEmpty()) {
            return;
        }
        if (i == dkbVar.g() - 1) {
            jnb.c();
            return;
        }
        long d2 = dkbVar.d(i + 1) - dkbVar.d(i);
        if (d2 > 0) {
            kv2Var.accept(new o63(d, d2, f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(dkb dkbVar, mkb mkbVar, kv2 kv2Var) {
        int a;
        boolean z;
        int i;
        long j = mkbVar.a;
        if (j == -9223372036854775807L) {
            a = 0;
        } else {
            a = dkbVar.a(j);
            if (a == -1) {
                a = dkbVar.g();
            }
            if (a > 0 && dkbVar.d(a - 1) == j) {
                a--;
            }
        }
        if (j != -9223372036854775807L && a < dkbVar.g()) {
            List f = dkbVar.f(j);
            long d = dkbVar.d(a);
            if (!f.isEmpty()) {
                long j2 = mkbVar.a;
                if (j2 < d) {
                    kv2Var.accept(new o63(j2, d - j2, f));
                    z = true;
                    for (i = a; i < dkbVar.g(); i++) {
                        a(dkbVar, i, kv2Var);
                    }
                    if (mkbVar.b) {
                        return;
                    }
                    if (z) {
                        a--;
                    }
                    for (int i2 = 0; i2 < a; i2++) {
                        a(dkbVar, i2, kv2Var);
                    }
                    if (z) {
                        kv2Var.accept(new o63(dkbVar.d(a), j - dkbVar.d(a), dkbVar.f(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < dkbVar.g()) {
        }
        if (mkbVar.b) {
        }
    }
}
