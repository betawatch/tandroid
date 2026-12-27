// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class er4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr4 b;

    public /* synthetic */ er4(fr4 fr4Var, byte b) {
        this.a = b;
        this.b = fr4Var;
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
        fr4 fr4Var = this.b;
        switch (b) {
            case 0:
                fr4Var.c();
                return;
            case 1:
                fr4Var.c();
                return;
            default:
                synchronized (fr4.l) {
                    xq4 xq4Var = fr4Var.a;
                    xq4Var.a();
                    ea7 a = ea7.a(xq4Var.a);
                    try {
                        x = fr4Var.c.x();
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
                            if (fr4Var.d.a(x)) {
                                j = fr4Var.d(x);
                                fr4Var.g(j);
                                fr4Var.b(x, j);
                                if (j.b == 4) {
                                    fr4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    fr4Var.k(new hr4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    fr4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    fr4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = fr4Var.j(x);
                    fr4Var.g(j);
                    fr4Var.b(x, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (hr4 e) {
                    fr4Var.k(e);
                    return;
                }
        }
    }
}
