// default package

import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class mj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj4 b;

    public /* synthetic */ mj4(nj4 nj4Var, byte b) {
        this.a = b;
        this.b = nj4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ia0 F0;
        ia0 j;
        int i;
        byte b = this.a;
        nj4 nj4Var = this.b;
        switch (b) {
            case 0:
                nj4Var.c();
                return;
            case 1:
                nj4Var.c();
                return;
            default:
                synchronized (nj4.l) {
                    gj4 gj4Var = nj4Var.a;
                    gj4Var.a();
                    th2 e = th2.e(gj4Var.a);
                    try {
                        F0 = nj4Var.c.F0();
                    } finally {
                        if (e != null) {
                            e.Q();
                        }
                    }
                }
                try {
                    int i2 = F0.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (nj4Var.d.a(F0)) {
                                j = nj4Var.d(F0);
                                nj4Var.g(j);
                                nj4Var.b(F0, j);
                                if (j.b == 4) {
                                    nj4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    nj4Var.k(new pj4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    nj4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    nj4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = nj4Var.j(F0);
                    nj4Var.g(j);
                    nj4Var.b(F0, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (pj4 e2) {
                    nj4Var.k(e2);
                    return;
                }
        }
    }
}
