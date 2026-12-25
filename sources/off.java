// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class off {
    public static void a(kxb kxbVar, int i, ly2 ly2Var) {
        long j = kxbVar.j(i);
        List p = kxbVar.p(j);
        if (p.isEmpty()) {
            return;
        }
        if (i == kxbVar.q() - 1) {
            qac.e();
            return;
        }
        long j2 = kxbVar.j(i + 1) - kxbVar.j(i);
        if (j2 > 0) {
            ly2Var.accept(new p93(j, j2, p));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(kxb kxbVar, txb txbVar, ly2 ly2Var) {
        int d;
        boolean z;
        int i;
        long j = txbVar.a;
        if (j == -9223372036854775807L) {
            d = 0;
        } else {
            d = kxbVar.d(j);
            if (d == -1) {
                d = kxbVar.q();
            }
            if (d > 0 && kxbVar.j(d - 1) == j) {
                d--;
            }
        }
        if (j != -9223372036854775807L && d < kxbVar.q()) {
            List p = kxbVar.p(j);
            long j2 = kxbVar.j(d);
            if (!p.isEmpty()) {
                long j3 = txbVar.a;
                if (j3 < j2) {
                    ly2Var.accept(new p93(j3, j2 - j3, p));
                    z = true;
                    for (i = d; i < kxbVar.q(); i++) {
                        a(kxbVar, i, ly2Var);
                    }
                    if (txbVar.b) {
                        return;
                    }
                    if (z) {
                        d--;
                    }
                    for (int i2 = 0; i2 < d; i2++) {
                        a(kxbVar, i2, ly2Var);
                    }
                    if (z) {
                        ly2Var.accept(new p93(kxbVar.j(d), j - kxbVar.j(d), kxbVar.p(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < kxbVar.q()) {
        }
        if (txbVar.b) {
        }
    }
}
