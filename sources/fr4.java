// default package

import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr4 b;

    public /* synthetic */ fr4(gr4 gr4Var, byte b) {
        this.a = b;
        this.b = gr4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ad0 x;
        ad0 j;
        int i;
        byte b = this.a;
        gr4 gr4Var = this.b;
        switch (b) {
            case 0:
                gr4Var.c();
                return;
            case 1:
                gr4Var.c();
                return;
            default:
                synchronized (gr4.l) {
                    yq4 yq4Var = gr4Var.a;
                    yq4Var.a();
                    sa7 a = sa7.a(yq4Var.a);
                    try {
                        x = gr4Var.c.x();
                    } finally {
                        if (a != null) {
                            a.F();
                        }
                    }
                }
                try {
                    int i2 = x.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (gr4Var.d.a(x)) {
                                j = gr4Var.d(x);
                                gr4Var.g(j);
                                gr4Var.b(x, j);
                                if (j.b == 4) {
                                    gr4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    gr4Var.k(new ir4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    gr4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    gr4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = gr4Var.j(x);
                    gr4Var.g(j);
                    gr4Var.b(x, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (ir4 e) {
                    gr4Var.k(e);
                    return;
                }
        }
    }
}
