// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ fo1(ku1 ku1Var, long j, boolean z) {
        this.b = ku1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.A9(j, z);
                break;
            default:
                pr1 pr1Var = ku1Var.e0;
                if (pr1Var != null) {
                    MediaController x = MediaController.x();
                    if (!pr1Var.Q2 && !pr1Var.x3 && x.I() && !x.J() && x.i1 == pr1Var.y3) {
                        pr1Var.g1 = false;
                        ow1 ow1Var = pr1Var.f1;
                        if (ow1Var != null) {
                            ow1Var.j(uy1.a, false);
                        }
                        pr1Var.A4 = true;
                        pr1Var.x3 = true;
                        iy1 iy1Var = pr1Var.R3;
                        if (iy1Var != null) {
                            iy1Var.r0(1);
                        }
                        pr1Var.L2(0, true);
                        if (z) {
                            pr1Var.S = true;
                            l lVar = pr1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            ut6 e0 = ut6.e0(pr1Var.U);
                            long j2 = pr1Var.I3;
                            ku1 ku1Var2 = pr1Var.H3;
                            e0.i2(j2, (ku1Var2 == null || !ku1Var2.B4) ? 0L : ku1Var2.b(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : x.l1;
                        pr1Var.a2 = currentTimeMillis;
                        ry1 ry1Var = pr1Var.c1;
                        if (ry1Var != null) {
                            ry1Var.b(currentTimeMillis);
                        }
                        pr1Var.m5 = true;
                        pr1Var.u2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fo1(ku1 ku1Var, boolean z, long j) {
        this.b = ku1Var;
        this.c = z;
        this.d = j;
    }
}
