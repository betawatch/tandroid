// default package

import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class tl4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul4 b;

    public /* synthetic */ tl4(ul4 ul4Var, byte b) {
        this.a = b;
        this.b = ul4Var;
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
        ul4 ul4Var = this.b;
        switch (b) {
            case 0:
                ul4Var.c();
                return;
            case 1:
                ul4Var.c();
                return;
            default:
                synchronized (ul4.l) {
                    ml4 ml4Var = ul4Var.a;
                    ml4Var.a();
                    y17 q = y17.q(ml4Var.a);
                    try {
                        z = ul4Var.c.z();
                    } finally {
                        if (q != null) {
                            q.Q();
                        }
                    }
                }
                try {
                    int i2 = z.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (ul4Var.d.a(z)) {
                                j = ul4Var.d(z);
                                ul4Var.g(j);
                                ul4Var.b(z, j);
                                if (j.b == 4) {
                                    ul4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    ul4Var.k(new wl4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    ul4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    ul4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = ul4Var.j(z);
                    ul4Var.g(j);
                    ul4Var.b(z, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (wl4 e) {
                    ul4Var.k(e);
                    return;
                }
        }
    }
}
