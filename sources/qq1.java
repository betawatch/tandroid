// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qq1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ qq1(wx1 wx1Var, long j, boolean z) {
        this.b = wx1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.x9(j, z);
                break;
            default:
                ju1 ju1Var = wx1Var.e0;
                if (ju1Var != null) {
                    MediaController x = MediaController.x();
                    if (!ju1Var.Q2 && !ju1Var.x3 && x.I() && !x.J() && x.i1 == ju1Var.y3) {
                        ju1Var.g1 = false;
                        a02 a02Var = ju1Var.f1;
                        if (a02Var != null) {
                            a02Var.j(k22.a, false);
                        }
                        ju1Var.A4 = true;
                        ju1Var.x3 = true;
                        y12 y12Var = ju1Var.R3;
                        if (y12Var != null) {
                            y12Var.u0(1);
                        }
                        ju1Var.K2(0, true);
                        if (z) {
                            ju1Var.S = true;
                            l lVar = ju1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            i57 e0 = i57.e0(ju1Var.U);
                            long j2 = ju1Var.I3;
                            wx1 wx1Var2 = ju1Var.H3;
                            e0.i2(j2, (wx1Var2 == null || !wx1Var2.B4) ? 0L : wx1Var2.c(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : x.l1;
                        ju1Var.a2 = currentTimeMillis;
                        h22 h22Var = ju1Var.c1;
                        if (h22Var != null) {
                            h22Var.b(currentTimeMillis);
                        }
                        ju1Var.m5 = true;
                        ju1Var.t2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qq1(wx1 wx1Var, boolean z, long j) {
        this.b = wx1Var;
        this.c = z;
        this.d = j;
    }
}
