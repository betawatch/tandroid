// default package

import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rm4 b;

    public /* synthetic */ qm4(rm4 rm4Var, byte b) {
        this.a = b;
        this.b = rm4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        rb0 B;
        rb0 j;
        int i;
        byte b = this.a;
        rm4 rm4Var = this.b;
        switch (b) {
            case 0:
                rm4Var.c();
                return;
            case 1:
                rm4Var.c();
                return;
            default:
                synchronized (rm4.l) {
                    jm4 jm4Var = rm4Var.a;
                    jm4Var.a();
                    v37 d = v37.d(jm4Var.a);
                    try {
                        B = rm4Var.c.B();
                    } finally {
                        if (d != null) {
                            d.O();
                        }
                    }
                }
                try {
                    int i2 = B.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (rm4Var.d.a(B)) {
                                j = rm4Var.d(B);
                                rm4Var.g(j);
                                rm4Var.b(B, j);
                                if (j.b == 4) {
                                    rm4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    rm4Var.k(new tm4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    rm4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    rm4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = rm4Var.j(B);
                    rm4Var.g(j);
                    rm4Var.b(B, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (tm4 e) {
                    rm4Var.k(e);
                    return;
                }
        }
    }
}
