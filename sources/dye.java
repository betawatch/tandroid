// default package

import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class dye {
    public static void a(ljb ljbVar, int i, ru2 ru2Var) {
        long u = ljbVar.u(i);
        List w = ljbVar.w(u);
        if (w.isEmpty()) {
            return;
        }
        if (i == ljbVar.y() - 1) {
            rmb.c();
            return;
        }
        long u2 = ljbVar.u(i + 1) - ljbVar.u(i);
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
    public static void b(ljb ljbVar, ujb ujbVar, ru2 ru2Var) {
        int h;
        boolean z;
        int i;
        long j = ujbVar.a;
        if (j == -9223372036854775807L) {
            h = 0;
        } else {
            h = ljbVar.h(j);
            if (h == -1) {
                h = ljbVar.y();
            }
            if (h > 0 && ljbVar.u(h - 1) == j) {
                h--;
            }
        }
        if (j != -9223372036854775807L && h < ljbVar.y()) {
            List w = ljbVar.w(j);
            long u = ljbVar.u(h);
            if (!w.isEmpty()) {
                long j2 = ujbVar.a;
                if (j2 < u) {
                    ru2Var.accept(new v53(j2, u - j2, w));
                    z = true;
                    for (i = h; i < ljbVar.y(); i++) {
                        a(ljbVar, i, ru2Var);
                    }
                    if (ujbVar.b) {
                        return;
                    }
                    if (z) {
                        h--;
                    }
                    for (int i2 = 0; i2 < h; i2++) {
                        a(ljbVar, i2, ru2Var);
                    }
                    if (z) {
                        ru2Var.accept(new v53(ljbVar.u(h), j - ljbVar.u(h), ljbVar.w(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < ljbVar.y()) {
        }
        if (ujbVar.b) {
        }
    }
}
