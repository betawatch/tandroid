// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class cf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf4 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ cf4(hf4 hf4Var, boolean z, byte b) {
        this.a = b;
        this.b = hf4Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        hf4 hf4Var = this.b;
        switch (b) {
            case 0:
                try {
                    hf4Var.i(0, z, false);
                    break;
                } catch (Exception unused) {
                    hf4Var.h(0, false);
                    return;
                }
            case 1:
                String str = hf4Var.P0;
                if (o21.a) {
                    cg4.b("finished downloading file to " + hf4Var.L0 + " time = " + (System.currentTimeMillis() - hf4Var.d1) + " dc = " + hf4Var.T + " size = " + bm.j0(hf4Var.b0, false, false));
                }
                if (z) {
                    int i = hf4Var.b1;
                    if (i == 50331648) {
                        zbb.c(hf4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        zbb.c(hf4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        zbb.c(hf4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str == null || !(str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            zbb.c(hf4Var.R).g(a.f(), 5, 1);
                        } else {
                            zbb.c(hf4Var.R).g(a.f(), 7, 1);
                        }
                    }
                }
                hf4Var.g0.c(hf4Var, hf4Var.L0);
                break;
            default:
                hf4Var.Q = 0L;
                hf4Var.c(null, true, true);
                hf4Var.y = z;
                if (hf4Var.j0 != 0 && !hf4Var.e && !hf4Var.j && !hf4Var.r0) {
                    hf4Var.r();
                }
                hf4Var.q(-1);
                break;
        }
    }
}
