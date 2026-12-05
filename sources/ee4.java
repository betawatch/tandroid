// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ee4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je4 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ee4(je4 je4Var, boolean z, byte b) {
        this.a = b;
        this.b = je4Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        je4 je4Var = this.b;
        switch (b) {
            case 0:
                try {
                    je4Var.i(0, z, false);
                    break;
                } catch (Exception unused) {
                    je4Var.h(0, false);
                    return;
                }
            case 1:
                String str = je4Var.P0;
                if (e21.a) {
                    ef4.b("finished downloading file to " + je4Var.L0 + " time = " + (System.currentTimeMillis() - je4Var.d1) + " dc = " + je4Var.T + " size = " + pl.j0(je4Var.b0, false, false));
                }
                if (z) {
                    int i = je4Var.b1;
                    if (i == 50331648) {
                        g9b.c(je4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        g9b.c(je4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        g9b.c(je4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str == null || !(str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            g9b.c(je4Var.R).g(a.f(), 5, 1);
                        } else {
                            g9b.c(je4Var.R).g(a.f(), 7, 1);
                        }
                    }
                }
                je4Var.g0.c(je4Var, je4Var.L0);
                break;
            default:
                je4Var.Q = 0L;
                je4Var.c(null, true, true);
                je4Var.y = z;
                if (je4Var.j0 != 0 && !je4Var.e && !je4Var.j && !je4Var.r0) {
                    je4Var.r();
                }
                je4Var.q(-1);
                break;
        }
    }
}
