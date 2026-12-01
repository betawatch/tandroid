// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class cye {
    public static void a(kjb kjbVar, int i, ru2 ru2Var) {
        long u = kjbVar.u(i);
        List w = kjbVar.w(u);
        if (w.isEmpty()) {
            return;
        }
        if (i == kjbVar.y() - 1) {
            qmb.c();
            return;
        }
        long u2 = kjbVar.u(i + 1) - kjbVar.u(i);
        if (u2 > 0) {
            ru2Var.accept(new v53(u, u2, w));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(kjb kjbVar, tjb tjbVar, ru2 ru2Var) {
        int h;
        boolean z;
        int i;
        long j = tjbVar.a;
        if (j == -9223372036854775807L) {
            h = 0;
        } else {
            h = kjbVar.h(j);
            if (h == -1) {
                h = kjbVar.y();
            }
            if (h > 0 && kjbVar.u(h - 1) == j) {
                h--;
            }
        }
        if (j != -9223372036854775807L && h < kjbVar.y()) {
            List w = kjbVar.w(j);
            long u = kjbVar.u(h);
            if (!w.isEmpty()) {
                long j2 = tjbVar.a;
                if (j2 < u) {
                    ru2Var.accept(new v53(j2, u - j2, w));
                    z = true;
                    for (i = h; i < kjbVar.y(); i++) {
                        a(kjbVar, i, ru2Var);
                    }
                    if (tjbVar.b) {
                        return;
                    }
                    if (z) {
                        h--;
                    }
                    for (int i2 = 0; i2 < h; i2++) {
                        a(kjbVar, i2, ru2Var);
                    }
                    if (z) {
                        ru2Var.accept(new v53(kjbVar.u(h), j - kjbVar.u(h), kjbVar.w(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < kjbVar.y()) {
        }
        if (tjbVar.b) {
        }
    }
}
