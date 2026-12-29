// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class kuh {
    public static void a(vob vobVar, int i, ov2 ov2Var) {
        long G = vobVar.G(i);
        List V = vobVar.V(G);
        if (V.isEmpty()) {
            return;
        }
        if (i == vobVar.o0() - 1) {
            rfe.a();
            return;
        }
        long G2 = vobVar.G(i + 1) - vobVar.G(i);
        if (G2 > 0) {
            ov2Var.accept(new n63(G, G2, V));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(vob vobVar, epb epbVar, ov2 ov2Var) {
        int g;
        boolean z;
        int i;
        long j = epbVar.a;
        if (j == -9223372036854775807L) {
            g = 0;
        } else {
            g = vobVar.g(j);
            if (g == -1) {
                g = vobVar.o0();
            }
            if (g > 0 && vobVar.G(g - 1) == j) {
                g--;
            }
        }
        if (j != -9223372036854775807L && g < vobVar.o0()) {
            List V = vobVar.V(j);
            long G = vobVar.G(g);
            if (!V.isEmpty()) {
                long j2 = epbVar.a;
                if (j2 < G) {
                    ov2Var.accept(new n63(j2, G - j2, V));
                    z = true;
                    for (i = g; i < vobVar.o0(); i++) {
                        a(vobVar, i, ov2Var);
                    }
                    if (epbVar.b) {
                        return;
                    }
                    if (z) {
                        g--;
                    }
                    for (int i2 = 0; i2 < g; i2++) {
                        a(vobVar, i2, ov2Var);
                    }
                    if (z) {
                        ov2Var.accept(new n63(vobVar.G(g), j - vobVar.G(g), vobVar.V(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < vobVar.o0()) {
        }
        if (epbVar.b) {
        }
    }
}
