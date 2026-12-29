// default package

import java.io.IOException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ln4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mn4 b;

    public /* synthetic */ ln4(mn4 mn4Var, byte b) {
        this.a = b;
        this.b = mn4Var;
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
        mn4 mn4Var = this.b;
        switch (b) {
            case 0:
                mn4Var.c();
                return;
            case 1:
                mn4Var.c();
                return;
            default:
                synchronized (mn4.l) {
                    en4 en4Var = mn4Var.a;
                    en4Var.a();
                    gj2 a = gj2.a(en4Var.a);
                    try {
                        S = mn4Var.c.S();
                    } finally {
                        if (a != null) {
                            a.g0();
                        }
                    }
                }
                try {
                    int i2 = S.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (mn4Var.d.a(S)) {
                                j = mn4Var.d(S);
                                mn4Var.g(j);
                                mn4Var.b(S, j);
                                if (j.b == 4) {
                                    mn4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    mn4Var.k(new on4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    mn4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    mn4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = mn4Var.j(S);
                    mn4Var.g(j);
                    mn4Var.b(S, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (on4 e) {
                    mn4Var.k(e);
                    return;
                }
        }
    }
}
