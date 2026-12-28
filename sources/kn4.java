// default package

import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class kn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln4 b;

    public /* synthetic */ kn4(ln4 ln4Var, byte b) {
        this.a = b;
        this.b = ln4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        kc0 S;
        kc0 j;
        int i;
        byte b = this.a;
        ln4 ln4Var = this.b;
        switch (b) {
            case 0:
                ln4Var.c();
                return;
            case 1:
                ln4Var.c();
                return;
            default:
                synchronized (ln4.l) {
                    dn4 dn4Var = ln4Var.a;
                    dn4Var.a();
                    fj2 a = fj2.a(dn4Var.a);
                    try {
                        S = ln4Var.c.S();
                    } finally {
                        if (a != null) {
                            a.h0();
                        }
                    }
                }
                try {
                    int i2 = S.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (ln4Var.d.a(S)) {
                                j = ln4Var.d(S);
                                ln4Var.g(j);
                                ln4Var.b(S, j);
                                if (j.b == 4) {
                                    ln4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    ln4Var.k(new nn4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    ln4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    ln4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = ln4Var.j(S);
                    ln4Var.g(j);
                    ln4Var.b(S, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (nn4 e) {
                    ln4Var.k(e);
                    return;
                }
        }
    }
}
