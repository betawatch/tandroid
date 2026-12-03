// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ mo1(bw1 bw1Var, long j, boolean z) {
        this.b = bw1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.p9(j, z);
                break;
            default:
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null) {
                    MediaController y = MediaController.y();
                    if (!ns1Var.N2 && !ns1Var.u3 && y.H() && !y.I() && y.h1 == ns1Var.v3) {
                        ns1Var.d1 = false;
                        by1 by1Var = ns1Var.c1;
                        if (by1Var != null) {
                            by1Var.j(h02.a, false);
                        }
                        ns1Var.x4 = true;
                        ns1Var.u3 = true;
                        zz1 zz1Var = ns1Var.O3;
                        if (zz1Var != null) {
                            zz1Var.z0(1);
                        }
                        ns1Var.D2(0, true);
                        if (z) {
                            ns1Var.P = true;
                            l lVar = ns1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            gw6 d0 = gw6.d0(ns1Var.R);
                            long j2 = ns1Var.F3;
                            bw1 bw1Var2 = ns1Var.E3;
                            d0.h2(j2, (bw1Var2 == null || !bw1Var2.x4) ? 0L : bw1Var2.c(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : y.l1;
                        ns1Var.X1 = currentTimeMillis;
                        f02 f02Var = ns1Var.Z0;
                        if (f02Var != null) {
                            f02Var.a(currentTimeMillis);
                        }
                        ns1Var.j5 = true;
                        ns1Var.o2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mo1(bw1 bw1Var, boolean z, long j) {
        this.b = bw1Var;
        this.c = z;
        this.d = j;
    }
}
