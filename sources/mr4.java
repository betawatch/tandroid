// default package

import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class mr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr4 b;

    public /* synthetic */ mr4(nr4 nr4Var, byte b) {
        this.a = b;
        this.b = nr4Var;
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
        nr4 nr4Var = this.b;
        switch (b) {
            case 0:
                nr4Var.c();
                return;
            case 1:
                nr4Var.c();
                return;
            default:
                synchronized (nr4.l) {
                    fr4 fr4Var = nr4Var.a;
                    fr4Var.a();
                    la7 b2 = la7.b(fr4Var.a);
                    try {
                        x = nr4Var.c.x();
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
                            if (nr4Var.d.a(x)) {
                                j = nr4Var.d(x);
                                nr4Var.g(j);
                                nr4Var.b(x, j);
                                if (j.b == 4) {
                                    nr4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    nr4Var.k(new pr4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    nr4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    nr4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = nr4Var.j(x);
                    nr4Var.g(j);
                    nr4Var.b(x, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (pr4 e) {
                    nr4Var.k(e);
                    return;
                }
        }
    }
}
