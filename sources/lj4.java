// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class lj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj4 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ lj4(qj4 qj4Var, boolean z, byte b) {
        this.a = b;
        this.b = qj4Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        qj4 qj4Var = this.b;
        switch (b) {
            case 0:
                try {
                    qj4Var.i(0, z, false);
                    break;
                } catch (Exception unused) {
                    qj4Var.h(0, false);
                    return;
                }
            case 1:
                String str = qj4Var.Q0;
                if (z31.a) {
                    lk4.b("finished downloading file to " + qj4Var.M0 + " time = " + (System.currentTimeMillis() - qj4Var.e1) + " dc = " + qj4Var.U + " size = " + an.j0(qj4Var.c0, false, false));
                }
                if (z) {
                    int i = qj4Var.c1;
                    if (i == 50331648) {
                        jkb.c(qj4Var.S).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        jkb.c(qj4Var.S).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        jkb.c(qj4Var.S).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str == null || !(str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            jkb.c(qj4Var.S).g(a.f(), 5, 1);
                        } else {
                            jkb.c(qj4Var.S).g(a.f(), 7, 1);
                        }
                    }
                }
                qj4Var.h0.c(qj4Var, qj4Var.M0);
                break;
            default:
                qj4Var.R = 0L;
                qj4Var.c(null, true, true);
                qj4Var.z = z;
                if (qj4Var.k0 != 0 && !qj4Var.e && !qj4Var.j && !qj4Var.s0) {
                    qj4Var.r();
                }
                qj4Var.q(-1);
                break;
        }
    }
}
