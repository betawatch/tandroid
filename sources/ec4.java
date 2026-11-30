// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ec4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc4 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ec4(jc4 jc4Var, boolean z, byte b) {
        this.a = b;
        this.b = jc4Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        jc4 jc4Var = this.b;
        switch (b) {
            case 0:
                try {
                    jc4Var.i(0, z, false);
                    break;
                } catch (Exception unused) {
                    jc4Var.h(0, false);
                    return;
                }
            case 1:
                String str = jc4Var.P0;
                if (g11.a) {
                    ed4.b("finished downloading file to " + jc4Var.L0 + " time = " + (System.currentTimeMillis() - jc4Var.d1) + " dc = " + jc4Var.T + " size = " + hl.j0(jc4Var.b0, false, false));
                }
                if (z) {
                    int i = jc4Var.b1;
                    if (i == 50331648) {
                        u5b.c(jc4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        u5b.c(jc4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        u5b.c(jc4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str == null || !(str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            u5b.c(jc4Var.R).g(a.f(), 5, 1);
                        } else {
                            u5b.c(jc4Var.R).g(a.f(), 7, 1);
                        }
                    }
                }
                jc4Var.g0.c(jc4Var, jc4Var.L0);
                break;
            default:
                jc4Var.Q = 0L;
                jc4Var.c(null, true, true);
                jc4Var.y = z;
                if (jc4Var.j0 != 0 && !jc4Var.e && !jc4Var.j && !jc4Var.r0) {
                    jc4Var.r();
                }
                jc4Var.q(-1);
                break;
        }
    }
}
