// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ lo1(zv1 zv1Var, long j, boolean z) {
        this.b = zv1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.q9(j, z);
                break;
            default:
                ns1 ns1Var = zv1Var.a0;
                if (ns1Var != null) {
                    MediaController z2 = MediaController.z();
                    if (!ns1Var.N2 && !ns1Var.u3 && z2.I() && !z2.J() && z2.h1 == ns1Var.v3) {
                        ns1Var.d1 = false;
                        ay1 ay1Var = ns1Var.c1;
                        if (ay1Var != null) {
                            ay1Var.j(f02.a, false);
                        }
                        ns1Var.x4 = true;
                        ns1Var.u3 = true;
                        xz1 xz1Var = ns1Var.O3;
                        if (xz1Var != null) {
                            xz1Var.v0(1);
                        }
                        ns1Var.H2(0, true);
                        if (z) {
                            ns1Var.P = true;
                            l lVar = ns1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            iu6 d0 = iu6.d0(ns1Var.R);
                            long j2 = ns1Var.F3;
                            zv1 zv1Var2 = ns1Var.E3;
                            d0.h2(j2, (zv1Var2 == null || !zv1Var2.x4) ? 0L : zv1Var2.c(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : z2.l1;
                        ns1Var.X1 = currentTimeMillis;
                        d02 d02Var = ns1Var.Z0;
                        if (d02Var != null) {
                            d02Var.a(currentTimeMillis);
                        }
                        ns1Var.j5 = true;
                        ns1Var.q2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ lo1(zv1 zv1Var, boolean z, long j) {
        this.b = zv1Var;
        this.c = z;
        this.d = j;
    }
}
