// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class jef {
    public static void a(owb owbVar, int i, kx2 kx2Var) {
        long d = owbVar.d(i);
        List h = owbVar.h(d);
        if (h.isEmpty()) {
            return;
        }
        if (i == owbVar.l() - 1) {
            wzb.a();
            return;
        }
        long d2 = owbVar.d(i + 1) - owbVar.d(i);
        if (d2 > 0) {
            kx2Var.accept(new n83(d, d2, h));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(owb owbVar, xwb xwbVar, kx2 kx2Var) {
        int a;
        boolean z;
        int i;
        long j = xwbVar.a;
        if (j == -9223372036854775807L) {
            a = 0;
        } else {
            a = owbVar.a(j);
            if (a == -1) {
                a = owbVar.l();
            }
            if (a > 0 && owbVar.d(a - 1) == j) {
                a--;
            }
        }
        if (j != -9223372036854775807L && a < owbVar.l()) {
            List h = owbVar.h(j);
            long d = owbVar.d(a);
            if (!h.isEmpty()) {
                long j2 = xwbVar.a;
                if (j2 < d) {
                    kx2Var.accept(new n83(j2, d - j2, h));
                    z = true;
                    for (i = a; i < owbVar.l(); i++) {
                        a(owbVar, i, kx2Var);
                    }
                    if (xwbVar.b) {
                        return;
                    }
                    if (z) {
                        a--;
                    }
                    for (int i2 = 0; i2 < a; i2++) {
                        a(owbVar, i2, kx2Var);
                    }
                    if (z) {
                        kx2Var.accept(new n83(owbVar.d(a), j - owbVar.d(a), owbVar.h(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < owbVar.l()) {
        }
        if (xwbVar.b) {
        }
    }
}
