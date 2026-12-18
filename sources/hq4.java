// default package

import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hq4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq4 b;

    public /* synthetic */ hq4(iq4 iq4Var, byte b) {
        this.a = b;
        this.b = iq4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        cc0 y;
        cc0 j;
        int i;
        byte b = this.a;
        iq4 iq4Var = this.b;
        switch (b) {
            case 0:
                iq4Var.c();
                return;
            case 1:
                iq4Var.c();
                return;
            default:
                synchronized (iq4.l) {
                    aq4 aq4Var = iq4Var.a;
                    aq4Var.a();
                    yk2 g = yk2.g(aq4Var.a);
                    try {
                        y = iq4Var.c.y();
                    } finally {
                        if (g != null) {
                            g.a0();
                        }
                    }
                }
                try {
                    int i2 = y.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (iq4Var.d.a(y)) {
                                j = iq4Var.d(y);
                                iq4Var.g(j);
                                iq4Var.b(y, j);
                                if (j.b == 4) {
                                    iq4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    iq4Var.k(new kq4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    iq4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    iq4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = iq4Var.j(y);
                    iq4Var.g(j);
                    iq4Var.b(y, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (kq4 e) {
                    iq4Var.k(e);
                    return;
                }
        }
    }
}
