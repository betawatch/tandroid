// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ lq1(qx1 qx1Var, long j, boolean z) {
        this.b = qx1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.A9(j, z);
                break;
            default:
                du1 du1Var = qx1Var.e0;
                if (du1Var != null) {
                    MediaController x = MediaController.x();
                    if (!du1Var.Q2 && !du1Var.x3 && x.I() && !x.J() && x.i1 == du1Var.y3) {
                        du1Var.g1 = false;
                        uz1 uz1Var = du1Var.f1;
                        if (uz1Var != null) {
                            uz1Var.j(e22.a, false);
                        }
                        du1Var.A4 = true;
                        du1Var.x3 = true;
                        s12 s12Var = du1Var.R3;
                        if (s12Var != null) {
                            s12Var.l0(1);
                        }
                        du1Var.K2(0, true);
                        if (z) {
                            du1Var.S = true;
                            l lVar = du1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            c57 e0 = c57.e0(du1Var.U);
                            long j2 = du1Var.I3;
                            qx1 qx1Var2 = du1Var.H3;
                            e0.i2(j2, (qx1Var2 == null || !qx1Var2.B4) ? 0L : qx1Var2.c(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : x.l1;
                        du1Var.a2 = currentTimeMillis;
                        b22 b22Var = du1Var.c1;
                        if (b22Var != null) {
                            b22Var.b(currentTimeMillis);
                        }
                        du1Var.m5 = true;
                        du1Var.t2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ lq1(qx1 qx1Var, boolean z, long j) {
        this.b = qx1Var;
        this.c = z;
        this.d = j;
    }
}
