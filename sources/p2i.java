// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class p2i {
    public static void a(ccb ccbVar, int i, ct2 ct2Var) {
        long v = ccbVar.v(i);
        List Q = ccbVar.Q(v);
        if (Q.isEmpty()) {
            return;
        }
        if (i == ccbVar.T() - 1) {
            fce.a();
            return;
        }
        long v2 = ccbVar.v(i + 1) - ccbVar.v(i);
        if (v2 > 0) {
            ct2Var.accept(new v33(v, v2, Q));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(ccb ccbVar, lcb lcbVar, ct2 ct2Var) {
        int a;
        boolean z;
        int i;
        long j = lcbVar.a;
        if (j == -9223372036854775807L) {
            a = 0;
        } else {
            a = ccbVar.a(j);
            if (a == -1) {
                a = ccbVar.T();
            }
            if (a > 0 && ccbVar.v(a - 1) == j) {
                a--;
            }
        }
        if (j != -9223372036854775807L && a < ccbVar.T()) {
            List Q = ccbVar.Q(j);
            long v = ccbVar.v(a);
            if (!Q.isEmpty()) {
                long j2 = lcbVar.a;
                if (j2 < v) {
                    ct2Var.accept(new v33(j2, v - j2, Q));
                    z = true;
                    for (i = a; i < ccbVar.T(); i++) {
                        a(ccbVar, i, ct2Var);
                    }
                    if (lcbVar.b) {
                        return;
                    }
                    if (z) {
                        a--;
                    }
                    for (int i2 = 0; i2 < a; i2++) {
                        a(ccbVar, i2, ct2Var);
                    }
                    if (z) {
                        ct2Var.accept(new v33(ccbVar.v(a), j - ccbVar.v(a), ccbVar.Q(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < ccbVar.T()) {
        }
        if (lcbVar.b) {
        }
    }
}
