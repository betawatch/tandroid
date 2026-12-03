// default package

import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class il4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl4 b;

    public /* synthetic */ il4(jl4 jl4Var, byte b) {
        this.a = b;
        this.b = jl4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        fb0 z;
        fb0 j;
        int i;
        byte b = this.a;
        jl4 jl4Var = this.b;
        switch (b) {
            case 0:
                jl4Var.c();
                return;
            case 1:
                jl4Var.c();
                return;
            default:
                synchronized (jl4.l) {
                    bl4 bl4Var = jl4Var.a;
                    bl4Var.a();
                    m17 e = m17.e(bl4Var.a);
                    try {
                        z = jl4Var.c.z();
                    } finally {
                        if (e != null) {
                            e.P();
                        }
                    }
                }
                try {
                    int i2 = z.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (jl4Var.d.a(z)) {
                                j = jl4Var.d(z);
                                jl4Var.g(j);
                                jl4Var.b(z, j);
                                if (j.b == 4) {
                                    jl4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    jl4Var.k(new ll4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    jl4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    jl4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = jl4Var.j(z);
                    jl4Var.g(j);
                    jl4Var.b(z, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (ll4 e2) {
                    jl4Var.k(e2);
                    return;
                }
        }
    }
}
