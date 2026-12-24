// default package

import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class or4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pr4 b;

    public /* synthetic */ or4(pr4 pr4Var, byte b) {
        this.a = b;
        this.b = pr4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        cd0 x;
        cd0 j;
        int i;
        byte b = this.a;
        pr4 pr4Var = this.b;
        switch (b) {
            case 0:
                pr4Var.c();
                return;
            case 1:
                pr4Var.c();
                return;
            default:
                synchronized (pr4.l) {
                    hr4 hr4Var = pr4Var.a;
                    hr4Var.a();
                    ab7 b2 = ab7.b(hr4Var.a);
                    try {
                        x = pr4Var.c.x();
                    } finally {
                        if (b2 != null) {
                            b2.M();
                        }
                    }
                }
                try {
                    int i2 = x.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (pr4Var.d.a(x)) {
                                j = pr4Var.d(x);
                                pr4Var.g(j);
                                pr4Var.b(x, j);
                                if (j.b == 4) {
                                    pr4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    pr4Var.k(new rr4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    pr4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    pr4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = pr4Var.j(x);
                    pr4Var.g(j);
                    pr4Var.b(x, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (rr4 e) {
                    pr4Var.k(e);
                    return;
                }
        }
    }
}
