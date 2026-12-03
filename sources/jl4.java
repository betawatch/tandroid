// default package

import java.io.IOException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class jl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kl4 b;

    public /* synthetic */ jl4(kl4 kl4Var, byte b) {
        this.a = b;
        this.b = kl4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        gb0 z;
        gb0 j;
        int i;
        byte b = this.a;
        kl4 kl4Var = this.b;
        switch (b) {
            case 0:
                kl4Var.c();
                return;
            case 1:
                kl4Var.c();
                return;
            default:
                synchronized (kl4.l) {
                    cl4 cl4Var = kl4Var.a;
                    cl4Var.a();
                    o17 e = o17.e(cl4Var.a);
                    try {
                        z = kl4Var.c.z();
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
                            if (kl4Var.d.a(z)) {
                                j = kl4Var.d(z);
                                kl4Var.g(j);
                                kl4Var.b(z, j);
                                if (j.b == 4) {
                                    kl4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    kl4Var.k(new ml4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    kl4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    kl4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = kl4Var.j(z);
                    kl4Var.g(j);
                    kl4Var.b(z, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (ml4 e2) {
                    kl4Var.k(e2);
                    return;
                }
        }
    }
}
