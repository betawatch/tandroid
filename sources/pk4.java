// default package

import java.io.IOException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class pk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk4 b;

    public /* synthetic */ pk4(qk4 qk4Var, byte b) {
        this.a = b;
        this.b = qk4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        sa0 y;
        sa0 j;
        int i;
        byte b = this.a;
        qk4 qk4Var = this.b;
        switch (b) {
            case 0:
                qk4Var.c();
                return;
            case 1:
                qk4Var.c();
                return;
            default:
                synchronized (qk4.l) {
                    ik4 ik4Var = qk4Var.a;
                    ik4Var.a();
                    t07 e = t07.e(ik4Var.a);
                    try {
                        y = qk4Var.c.y();
                    } finally {
                        if (e != null) {
                            e.Q();
                        }
                    }
                }
                try {
                    int i2 = y.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (qk4Var.d.a(y)) {
                                j = qk4Var.d(y);
                                qk4Var.g(j);
                                qk4Var.b(y, j);
                                if (j.b == 4) {
                                    qk4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    qk4Var.k(new sk4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    qk4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    qk4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = qk4Var.j(y);
                    qk4Var.g(j);
                    qk4Var.b(y, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (sk4 e2) {
                    qk4Var.k(e2);
                    return;
                }
        }
    }
}
