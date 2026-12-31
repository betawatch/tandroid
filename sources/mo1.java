// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ mo1(wu1 wu1Var, long j, boolean z) {
        this.b = wu1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.A9(j, z);
                break;
            default:
                xr1 xr1Var = wu1Var.e0;
                if (xr1Var != null) {
                    MediaController x = MediaController.x();
                    if (!xr1Var.Q2 && !xr1Var.x3 && x.I() && !x.J() && x.i1 == xr1Var.y3) {
                        xr1Var.g1 = false;
                        ax1 ax1Var = xr1Var.f1;
                        if (ax1Var != null) {
                            ax1Var.j(hz1.a, false);
                        }
                        xr1Var.A4 = true;
                        xr1Var.x3 = true;
                        vy1 vy1Var = xr1Var.R3;
                        if (vy1Var != null) {
                            vy1Var.m0(1);
                        }
                        xr1Var.L2(0, true);
                        if (z) {
                            xr1Var.S = true;
                            l lVar = xr1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            cw6 e0 = cw6.e0(xr1Var.U);
                            long j2 = xr1Var.I3;
                            wu1 wu1Var2 = xr1Var.H3;
                            e0.i2(j2, (wu1Var2 == null || !wu1Var2.B4) ? 0L : wu1Var2.b(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : x.l1;
                        xr1Var.a2 = currentTimeMillis;
                        ez1 ez1Var = xr1Var.c1;
                        if (ez1Var != null) {
                            ez1Var.b(currentTimeMillis);
                        }
                        xr1Var.m5 = true;
                        xr1Var.u2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mo1(wu1 wu1Var, boolean z, long j) {
        this.b = wu1Var;
        this.c = z;
        this.d = j;
    }
}
