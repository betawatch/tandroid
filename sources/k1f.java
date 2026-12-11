// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class k1f {
    public static void a(rmb rmbVar, int i, sv2 sv2Var) {
        long i2 = rmbVar.i(i);
        List n = rmbVar.n(i2);
        if (n.isEmpty()) {
            return;
        }
        if (i == rmbVar.s() - 1) {
            xpb.b();
            return;
        }
        long i3 = rmbVar.i(i + 1) - rmbVar.i(i);
        if (i3 > 0) {
            sv2Var.accept(new w63(i2, i3, n));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(rmb rmbVar, anb anbVar, sv2 sv2Var) {
        int g;
        boolean z;
        int i;
        long j = anbVar.a;
        if (j == -9223372036854775807L) {
            g = 0;
        } else {
            g = rmbVar.g(j);
            if (g == -1) {
                g = rmbVar.s();
            }
            if (g > 0 && rmbVar.i(g - 1) == j) {
                g--;
            }
        }
        if (j != -9223372036854775807L && g < rmbVar.s()) {
            List n = rmbVar.n(j);
            long i2 = rmbVar.i(g);
            if (!n.isEmpty()) {
                long j2 = anbVar.a;
                if (j2 < i2) {
                    sv2Var.accept(new w63(j2, i2 - j2, n));
                    z = true;
                    for (i = g; i < rmbVar.s(); i++) {
                        a(rmbVar, i, sv2Var);
                    }
                    if (anbVar.b) {
                        return;
                    }
                    if (z) {
                        g--;
                    }
                    for (int i3 = 0; i3 < g; i3++) {
                        a(rmbVar, i3, sv2Var);
                    }
                    if (z) {
                        sv2Var.accept(new w63(rmbVar.i(g), j - rmbVar.i(g), rmbVar.n(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < rmbVar.s()) {
        }
        if (anbVar.b) {
        }
    }
}
