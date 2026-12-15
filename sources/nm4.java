// default package

import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class nm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om4 b;

    public /* synthetic */ nm4(om4 om4Var, byte b) {
        this.a = b;
        this.b = om4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        rb0 y;
        rb0 j;
        int i;
        byte b = this.a;
        om4 om4Var = this.b;
        switch (b) {
            case 0:
                om4Var.c();
                return;
            case 1:
                om4Var.c();
                return;
            default:
                synchronized (om4.l) {
                    gm4 gm4Var = om4Var.a;
                    gm4Var.a();
                    r37 d = r37.d(gm4Var.a);
                    try {
                        y = om4Var.c.y();
                    } finally {
                        if (d != null) {
                            d.O();
                        }
                    }
                }
                try {
                    int i2 = y.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (om4Var.d.a(y)) {
                                j = om4Var.d(y);
                                om4Var.g(j);
                                om4Var.b(y, j);
                                if (j.b == 4) {
                                    om4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    om4Var.k(new qm4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    om4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    om4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = om4Var.j(y);
                    om4Var.g(j);
                    om4Var.b(y, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (qm4 e) {
                    om4Var.k(e);
                    return;
                }
        }
    }
}
