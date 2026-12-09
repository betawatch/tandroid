// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class t1f {
    public static void a(vmb vmbVar, int i, uv2 uv2Var) {
        long i2 = vmbVar.i(i);
        List m = vmbVar.m(i2);
        if (m.isEmpty()) {
            return;
        }
        if (i == vmbVar.q() - 1) {
            bqb.b();
            return;
        }
        long i3 = vmbVar.i(i + 1) - vmbVar.i(i);
        if (i3 > 0) {
            uv2Var.accept(new y63(i2, i3, m));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(vmb vmbVar, enb enbVar, uv2 uv2Var) {
        int g;
        boolean z;
        int i;
        long j = enbVar.a;
        if (j == -9223372036854775807L) {
            g = 0;
        } else {
            g = vmbVar.g(j);
            if (g == -1) {
                g = vmbVar.q();
            }
            if (g > 0 && vmbVar.i(g - 1) == j) {
                g--;
            }
        }
        if (j != -9223372036854775807L && g < vmbVar.q()) {
            List m = vmbVar.m(j);
            long i2 = vmbVar.i(g);
            if (!m.isEmpty()) {
                long j2 = enbVar.a;
                if (j2 < i2) {
                    uv2Var.accept(new y63(j2, i2 - j2, m));
                    z = true;
                    for (i = g; i < vmbVar.q(); i++) {
                        a(vmbVar, i, uv2Var);
                    }
                    if (enbVar.b) {
                        return;
                    }
                    if (z) {
                        g--;
                    }
                    for (int i3 = 0; i3 < g; i3++) {
                        a(vmbVar, i3, uv2Var);
                    }
                    if (z) {
                        uv2Var.accept(new y63(vmbVar.i(g), j - vmbVar.i(g), vmbVar.m(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < vmbVar.q()) {
        }
        if (enbVar.b) {
        }
    }
}
