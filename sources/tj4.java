// default package

import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uj4 b;

    public /* synthetic */ tj4(uj4 uj4Var, byte b) {
        this.a = b;
        this.b = uj4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ia0 B0;
        ia0 j;
        int i;
        byte b = this.a;
        uj4 uj4Var = this.b;
        switch (b) {
            case 0:
                uj4Var.c();
                return;
            case 1:
                uj4Var.c();
                return;
            default:
                synchronized (uj4.l) {
                    mj4 mj4Var = uj4Var.a;
                    mj4Var.a();
                    uh2 k = uh2.k(mj4Var.a);
                    try {
                        B0 = uj4Var.c.B0();
                    } finally {
                        if (k != null) {
                            k.U();
                        }
                    }
                }
                try {
                    int i2 = B0.b;
                    if (!(i2 == 5)) {
                        if (!(i2 == 3)) {
                            if (uj4Var.d.a(B0)) {
                                j = uj4Var.d(B0);
                                uj4Var.g(j);
                                uj4Var.b(B0, j);
                                if (j.b == 4) {
                                    uj4Var.m(j.a);
                                }
                                i = j.b;
                                if (i != 5) {
                                    uj4Var.k(new wj4());
                                    return;
                                } else if (i == 2 || i == 1) {
                                    uj4Var.k(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                                    return;
                                } else {
                                    uj4Var.l(j);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    j = uj4Var.j(B0);
                    uj4Var.g(j);
                    uj4Var.b(B0, j);
                    if (j.b == 4) {
                    }
                    i = j.b;
                    if (i != 5) {
                    }
                } catch (wj4 e) {
                    uj4Var.k(e);
                    return;
                }
        }
    }
}
