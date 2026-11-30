// default package

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class cve {
    public static void a(ygb ygbVar, int i, xt2 xt2Var) {
        long i2 = ygbVar.i(i);
        List l = ygbVar.l(i2);
        if (l.isEmpty()) {
            return;
        }
        if (i == ygbVar.q() - 1) {
            wtb.g();
            return;
        }
        long i3 = ygbVar.i(i + 1) - ygbVar.i(i);
        if (i3 > 0) {
            xt2Var.accept(new y43(i2, i3, l));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(ygb ygbVar, hhb hhbVar, xt2 xt2Var) {
        int b;
        boolean z;
        int i;
        long j = hhbVar.a;
        if (j == -9223372036854775807L) {
            b = 0;
        } else {
            b = ygbVar.b(j);
            if (b == -1) {
                b = ygbVar.q();
            }
            if (b > 0 && ygbVar.i(b - 1) == j) {
                b--;
            }
        }
        if (j != -9223372036854775807L && b < ygbVar.q()) {
            List l = ygbVar.l(j);
            long i2 = ygbVar.i(b);
            if (!l.isEmpty()) {
                long j2 = hhbVar.a;
                if (j2 < i2) {
                    xt2Var.accept(new y43(j2, i2 - j2, l));
                    z = true;
                    for (i = b; i < ygbVar.q(); i++) {
                        a(ygbVar, i, xt2Var);
                    }
                    if (hhbVar.b) {
                        return;
                    }
                    if (z) {
                        b--;
                    }
                    for (int i3 = 0; i3 < b; i3++) {
                        a(ygbVar, i3, xt2Var);
                    }
                    if (z) {
                        xt2Var.accept(new y43(ygbVar.i(b), j - ygbVar.i(b), ygbVar.l(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < ygbVar.q()) {
        }
        if (hhbVar.b) {
        }
    }
}
