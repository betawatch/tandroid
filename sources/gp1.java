// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ gp1(yv1 yv1Var, long j, boolean z) {
        this.b = yv1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.A9(j, z);
                break;
            default:
                rs1 rs1Var = yv1Var.e0;
                if (rs1Var != null) {
                    MediaController x = MediaController.x();
                    if (!rs1Var.Q2 && !rs1Var.x3 && x.I() && !x.J() && x.i1 == rs1Var.y3) {
                        rs1Var.g1 = false;
                        ay1 ay1Var = rs1Var.f1;
                        if (ay1Var != null) {
                            ay1Var.j(k02.a, false);
                        }
                        rs1Var.A4 = true;
                        rs1Var.x3 = true;
                        yz1 yz1Var = rs1Var.R3;
                        if (yz1Var != null) {
                            yz1Var.a0(1);
                        }
                        rs1Var.K2(0, true);
                        if (z) {
                            rs1Var.S = true;
                            l lVar = rs1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            sy6 e0 = sy6.e0(rs1Var.U);
                            long j2 = rs1Var.I3;
                            yv1 yv1Var2 = rs1Var.H3;
                            e0.i2(j2, (yv1Var2 == null || !yv1Var2.B4) ? 0L : yv1Var2.b(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : x.l1;
                        rs1Var.a2 = currentTimeMillis;
                        h02 h02Var = rs1Var.c1;
                        if (h02Var != null) {
                            h02Var.b(currentTimeMillis);
                        }
                        rs1Var.m5 = true;
                        rs1Var.t2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ gp1(yv1 yv1Var, boolean z, long j) {
        this.b = yv1Var;
        this.c = z;
        this.d = j;
    }
}
