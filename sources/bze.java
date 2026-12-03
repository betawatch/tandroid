// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class bze {
    public static void a(ekb ekbVar, int i, kv2 kv2Var) {
        long d = ekbVar.d(i);
        List f = ekbVar.f(d);
        if (f.isEmpty()) {
            return;
        }
        if (i == ekbVar.g() - 1) {
            knb.c();
            return;
        }
        long d2 = ekbVar.d(i + 1) - ekbVar.d(i);
        if (d2 > 0) {
            kv2Var.accept(new o63(d, d2, f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(ekb ekbVar, nkb nkbVar, kv2 kv2Var) {
        int a;
        boolean z;
        int i;
        long j = nkbVar.a;
        if (j == -9223372036854775807L) {
            a = 0;
        } else {
            a = ekbVar.a(j);
            if (a == -1) {
                a = ekbVar.g();
            }
            if (a > 0 && ekbVar.d(a - 1) == j) {
                a--;
            }
        }
        if (j != -9223372036854775807L && a < ekbVar.g()) {
            List f = ekbVar.f(j);
            long d = ekbVar.d(a);
            if (!f.isEmpty()) {
                long j2 = nkbVar.a;
                if (j2 < d) {
                    kv2Var.accept(new o63(j2, d - j2, f));
                    z = true;
                    for (i = a; i < ekbVar.g(); i++) {
                        a(ekbVar, i, kv2Var);
                    }
                    if (nkbVar.b) {
                        return;
                    }
                    if (z) {
                        a--;
                    }
                    for (int i2 = 0; i2 < a; i2++) {
                        a(ekbVar, i2, kv2Var);
                    }
                    if (z) {
                        kv2Var.accept(new o63(ekbVar.d(a), j - ekbVar.d(a), ekbVar.f(j)));
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        while (i < ekbVar.g()) {
        }
        if (nkbVar.b) {
        }
    }
}
