// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class v0f {
    public static void a(zlb zlbVar, int i, ov2 ov2Var) {
        long d = zlbVar.d(i);
        List f = zlbVar.f(d);
        if (f.isEmpty()) {
            return;
        }
        if (i == zlbVar.g() - 1) {
            fpb.b();
            return;
        }
        long d2 = zlbVar.d(i + 1) - zlbVar.d(i);
        if (d2 > 0) {
            ov2Var.accept(new s63(d, d2, f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(zlb zlbVar, imb imbVar, ov2 ov2Var) {
        int a;
        boolean z;
        int i;
        long j = imbVar.a;
        if (j == -9223372036854775807L) {
            a = 0;
        } else {
            a = zlbVar.a(j);
            if (a == -1) {
                a = zlbVar.g();
            }
            if (a > 0 && zlbVar.d(a - 1) == j) {
                a--;
            }
        }
        if (j != -9223372036854775807L && a < zlbVar.g()) {
            List f = zlbVar.f(j);
            long d = zlbVar.d(a);
            if (!f.isEmpty()) {
                long j2 = imbVar.a;
                if (j2 < d) {
                    ov2Var.accept(new s63(j2, d - j2, f));
                    z = true;
                    for (i = a; i < zlbVar.g(); i++) {
                        a(zlbVar, i, ov2Var);
                    }
                    if (imbVar.b) {
                        return;
                    }
                    if (z) {
                        a--;
                    }
                    for (int i2 = 0; i2 < a; i2++) {
                        a(zlbVar, i2, ov2Var);
                    }
                    if (z) {
                        ov2Var.accept(new s63(zlbVar.d(a), j - zlbVar.d(a), zlbVar.f(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < zlbVar.g()) {
        }
        if (imbVar.b) {
        }
    }
}
