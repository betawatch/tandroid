// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class bf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf4 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ bf4(gf4 gf4Var, boolean z, byte b) {
        this.a = b;
        this.b = gf4Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                try {
                    gf4Var.i(0, z, false);
                    break;
                } catch (Exception unused) {
                    gf4Var.h(0, false);
                    return;
                }
            case 1:
                String str = gf4Var.P0;
                if (o21.a) {
                    bg4.b("finished downloading file to " + gf4Var.L0 + " time = " + (System.currentTimeMillis() - gf4Var.d1) + " dc = " + gf4Var.T + " size = " + bm.j0(gf4Var.b0, false, false));
                }
                if (z) {
                    int i = gf4Var.b1;
                    if (i == 50331648) {
                        wbb.c(gf4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        wbb.c(gf4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        wbb.c(gf4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str == null || !(str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            wbb.c(gf4Var.R).g(a.f(), 5, 1);
                        } else {
                            wbb.c(gf4Var.R).g(a.f(), 7, 1);
                        }
                    }
                }
                gf4Var.g0.c(gf4Var, gf4Var.L0);
                break;
            default:
                gf4Var.Q = 0L;
                gf4Var.c(null, true, true);
                gf4Var.y = z;
                if (gf4Var.j0 != 0 && !gf4Var.e && !gf4Var.j && !gf4Var.r0) {
                    gf4Var.r();
                }
                gf4Var.q(-1);
                break;
        }
    }
}
