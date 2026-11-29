// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class rve {
    public static void a(ihb ihbVar, int i, tu2 tu2Var) {
        long i2 = ihbVar.i(i);
        List m = ihbVar.m(i2);
        if (m.isEmpty()) {
            return;
        }
        if (i == ihbVar.q() - 1) {
            okb.c();
            return;
        }
        long i3 = ihbVar.i(i + 1) - ihbVar.i(i);
        if (i3 > 0) {
            tu2Var.accept(new w53(i2, i3, m));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(ihb ihbVar, rhb rhbVar, tu2 tu2Var) {
        int b;
        boolean z;
        int i;
        long j = rhbVar.a;
        if (j == -9223372036854775807L) {
            b = 0;
        } else {
            b = ihbVar.b(j);
            if (b == -1) {
                b = ihbVar.q();
            }
            if (b > 0 && ihbVar.i(b - 1) == j) {
                b--;
            }
        }
        if (j != -9223372036854775807L && b < ihbVar.q()) {
            List m = ihbVar.m(j);
            long i2 = ihbVar.i(b);
            if (!m.isEmpty()) {
                long j2 = rhbVar.a;
                if (j2 < i2) {
                    tu2Var.accept(new w53(j2, i2 - j2, m));
                    z = true;
                    for (i = b; i < ihbVar.q(); i++) {
                        a(ihbVar, i, tu2Var);
                    }
                    if (rhbVar.b) {
                        return;
                    }
                    if (z) {
                        b--;
                    }
                    for (int i3 = 0; i3 < b; i3++) {
                        a(ihbVar, i3, tu2Var);
                    }
                    if (z) {
                        tu2Var.accept(new w53(ihbVar.i(b), j - ihbVar.i(b), ihbVar.m(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < ihbVar.q()) {
        }
        if (rhbVar.b) {
        }
    }
}
