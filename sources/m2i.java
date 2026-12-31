// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class m2i {
    public static void a(khb khbVar, int i, zt2 zt2Var) {
        long F = khbVar.F(i);
        List Z = khbVar.Z(F);
        if (Z.isEmpty()) {
            return;
        }
        if (i == khbVar.y0() - 1) {
            une.a();
            return;
        }
        long F2 = khbVar.F(i + 1) - khbVar.F(i);
        if (F2 > 0) {
            zt2Var.accept(new y43(F, F2, Z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(khb khbVar, thb thbVar, zt2 zt2Var) {
        int e;
        boolean z;
        int i;
        long j = thbVar.a;
        if (j == -9223372036854775807L) {
            e = 0;
        } else {
            e = khbVar.e(j);
            if (e == -1) {
                e = khbVar.y0();
            }
            if (e > 0 && khbVar.F(e - 1) == j) {
                e--;
            }
        }
        if (j != -9223372036854775807L && e < khbVar.y0()) {
            List Z = khbVar.Z(j);
            long F = khbVar.F(e);
            if (!Z.isEmpty()) {
                long j2 = thbVar.a;
                if (j2 < F) {
                    zt2Var.accept(new y43(j2, F - j2, Z));
                    z = true;
                    for (i = e; i < khbVar.y0(); i++) {
                        a(khbVar, i, zt2Var);
                    }
                    if (thbVar.b) {
                        return;
                    }
                    if (z) {
                        e--;
                    }
                    for (int i2 = 0; i2 < e; i2++) {
                        a(khbVar, i2, zt2Var);
                    }
                    if (z) {
                        zt2Var.accept(new y43(khbVar.F(e), j - khbVar.F(e), khbVar.Z(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < khbVar.y0()) {
        }
        if (thbVar.b) {
        }
    }
}
