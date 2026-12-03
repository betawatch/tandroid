// default package

import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class aze {
    public static void a(ekb ekbVar, int i, lv2 lv2Var) {
        long d = ekbVar.d(i);
        List f = ekbVar.f(d);
        if (f.isEmpty()) {
            return;
        }
        if (i == ekbVar.g() - 1) {
            knb.c();
            return;
        }
        long d2 = ekbVar.d(i + 1) - ekbVar.d(i);
        if (d2 > 0) {
            lv2Var.accept(new p63(d, d2, f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(ekb ekbVar, nkb nkbVar, lv2 lv2Var) {
        int a;
        boolean z;
        int i;
        long j = nkbVar.a;
        if (j == -9223372036854775807L) {
            a = 0;
        } else {
            a = ekbVar.a(j);
            if (a == -1) {
                a = ekbVar.g();
            }
            if (a > 0 && ekbVar.d(a - 1) == j) {
                a--;
            }
        }
        if (j != -9223372036854775807L && a < ekbVar.g()) {
            List f = ekbVar.f(j);
            long d = ekbVar.d(a);
            if (!f.isEmpty()) {
                long j2 = nkbVar.a;
                if (j2 < d) {
                    lv2Var.accept(new p63(j2, d - j2, f));
                    z = true;
                    for (i = a; i < ekbVar.g(); i++) {
                        a(ekbVar, i, lv2Var);
                    }
                    if (nkbVar.b) {
                        return;
                    }
                    if (z) {
                        a--;
                    }
                    for (int i2 = 0; i2 < a; i2++) {
                        a(ekbVar, i2, lv2Var);
                    }
                    if (z) {
                        lv2Var.accept(new p63(ekbVar.d(a), j - ekbVar.d(a), ekbVar.f(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < ekbVar.g()) {
        }
        if (nkbVar.b) {
        }
    }
}
