// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class sqh {
    public static void a(nmb nmbVar, int i, nv2 nv2Var) {
        long G = nmbVar.G(i);
        List S = nmbVar.S(G);
        if (S.isEmpty()) {
            return;
        }
        if (i == nmbVar.n0() - 1) {
            vce.a();
            return;
        }
        long G2 = nmbVar.G(i + 1) - nmbVar.G(i);
        if (G2 > 0) {
            nv2Var.accept(new m63(G, G2, S));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(nmb nmbVar, wmb wmbVar, nv2 nv2Var) {
        int g;
        boolean z;
        int i;
        long j = wmbVar.a;
        if (j == -9223372036854775807L) {
            g = 0;
        } else {
            g = nmbVar.g(j);
            if (g == -1) {
                g = nmbVar.n0();
            }
            if (g > 0 && nmbVar.G(g - 1) == j) {
                g--;
            }
        }
        if (j != -9223372036854775807L && g < nmbVar.n0()) {
            List S = nmbVar.S(j);
            long G = nmbVar.G(g);
            if (!S.isEmpty()) {
                long j2 = wmbVar.a;
                if (j2 < G) {
                    nv2Var.accept(new m63(j2, G - j2, S));
                    z = true;
                    for (i = g; i < nmbVar.n0(); i++) {
                        a(nmbVar, i, nv2Var);
                    }
                    if (wmbVar.b) {
                        return;
                    }
                    if (z) {
                        g--;
                    }
                    for (int i2 = 0; i2 < g; i2++) {
                        a(nmbVar, i2, nv2Var);
                    }
                    if (z) {
                        nv2Var.accept(new m63(nmbVar.G(g), j - nmbVar.G(g), nmbVar.S(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < nmbVar.n0()) {
        }
        if (wmbVar.b) {
        }
    }
}
