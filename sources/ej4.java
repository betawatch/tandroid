// default package

import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ej4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fj4 b;

    public /* synthetic */ ej4(fj4 fj4Var, byte b) {
        this.a = b;
        this.b = fj4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ec0 f0;
        ec0 j;
        int i;
        byte b = this.a;
        fj4 fj4Var = this.b;
        switch (b) {
            case 0:
                fj4Var.c();
                return;
            case 1:
                fj4Var.c();
                return;
            default:
                synchronized (fj4.l) {
                    xi4 xi4Var = fj4Var.a;
                    xi4Var.a();
                    yg2 d = yg2.d(xi4Var.a);
                    try {
                        f0 = fj4Var.c.f0();
                    } finally {
                        if (d != null) {
                            d.Z();
                        }
                    }
                }
                try {
                    int i2 = f0.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (fj4Var.d.a(f0)) {
                                j = fj4Var.d(f0);
                                fj4Var.g(j);
                                fj4Var.b(f0, j);
                                if (j.b == 4) {
                                    fj4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    fj4Var.k(new hj4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    fj4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    fj4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = fj4Var.j(f0);
                    fj4Var.g(j);
                    fj4Var.b(f0, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (hj4 e) {
                    fj4Var.k(e);
                    return;
                }
        }
    }
}
