// default package

import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class pm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm4 b;

    public /* synthetic */ pm4(qm4 qm4Var, byte b) {
        this.a = b;
        this.b = qm4Var;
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
        qm4 qm4Var = this.b;
        switch (b) {
            case 0:
                qm4Var.c();
                return;
            case 1:
                qm4Var.c();
                return;
            default:
                synchronized (qm4.l) {
                    im4 im4Var = qm4Var.a;
                    im4Var.a();
                    u37 d = u37.d(im4Var.a);
                    try {
                        y = qm4Var.c.y();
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
                            if (qm4Var.d.a(y)) {
                                j = qm4Var.d(y);
                                qm4Var.g(j);
                                qm4Var.b(y, j);
                                if (j.b == 4) {
                                    qm4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    qm4Var.k(new sm4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    qm4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    qm4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = qm4Var.j(y);
                    qm4Var.g(j);
                    qm4Var.b(y, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (sm4 e) {
                    qm4Var.k(e);
                    return;
                }
        }
    }
}
