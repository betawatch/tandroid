// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ad4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd4 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ad4(fd4 fd4Var, boolean z, byte b) {
        this.a = b;
        this.b = fd4Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        fd4 fd4Var = this.b;
        switch (b) {
            case 0:
                try {
                    fd4Var.i(0, z, false);
                    break;
                } catch (Exception unused) {
                    fd4Var.h(0, false);
                    return;
                }
            case 1:
                String str = fd4Var.P0;
                if (r11.a) {
                    ae4.b("finished downloading file to " + fd4Var.L0 + " time = " + (System.currentTimeMillis() - fd4Var.d1) + " dc = " + fd4Var.T + " size = " + gl.j0(fd4Var.b0, false, false));
                }
                if (z) {
                    int i = fd4Var.b1;
                    if (i == 50331648) {
                        z6b.c(fd4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        z6b.c(fd4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        z6b.c(fd4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str == null || !(str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            z6b.c(fd4Var.R).g(a.f(), 5, 1);
                        } else {
                            z6b.c(fd4Var.R).g(a.f(), 7, 1);
                        }
                    }
                }
                fd4Var.g0.c(fd4Var, fd4Var.L0);
                break;
            default:
                fd4Var.Q = 0L;
                fd4Var.c(null, true, true);
                fd4Var.y = z;
                if (fd4Var.j0 != 0 && !fd4Var.e && !fd4Var.j && !fd4Var.r0) {
                    fd4Var.r();
                }
                fd4Var.q(-1);
                break;
        }
    }
}
