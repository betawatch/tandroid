// default package

import java.io.IOException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class jm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ km4 b;

    public /* synthetic */ jm4(km4 km4Var, byte b) {
        this.a = b;
        this.b = km4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        rb0 B;
        rb0 j;
        int i;
        byte b = this.a;
        km4 km4Var = this.b;
        switch (b) {
            case 0:
                km4Var.c();
                return;
            case 1:
                km4Var.c();
                return;
            default:
                synchronized (km4.l) {
                    dm4 dm4Var = km4Var.a;
                    dm4Var.a();
                    vj2 b2 = vj2.b(dm4Var.a);
                    try {
                        B = km4Var.c.B();
                    } finally {
                        if (b2 != null) {
                            b2.Y();
                        }
                    }
                }
                try {
                    int i2 = B.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (km4Var.d.a(B)) {
                                j = km4Var.d(B);
                                km4Var.g(j);
                                km4Var.b(B, j);
                                if (j.b == 4) {
                                    km4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    km4Var.k(new mm4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    km4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    km4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = km4Var.j(B);
                    km4Var.g(j);
                    km4Var.b(B, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (mm4 e) {
                    km4Var.k(e);
                    return;
                }
        }
    }
}
