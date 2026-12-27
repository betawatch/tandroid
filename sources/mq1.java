// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ mq1(rx1 rx1Var, long j, boolean z) {
        this.b = rx1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.A9(j, z);
                break;
            default:
                eu1 eu1Var = rx1Var.e0;
                if (eu1Var != null) {
                    MediaController x = MediaController.x();
                    if (!eu1Var.Q2 && !eu1Var.x3 && x.I() && !x.J() && x.i1 == eu1Var.y3) {
                        eu1Var.g1 = false;
                        vz1 vz1Var = eu1Var.f1;
                        if (vz1Var != null) {
                            vz1Var.j(f22.a, false);
                        }
                        eu1Var.A4 = true;
                        eu1Var.x3 = true;
                        t12 t12Var = eu1Var.R3;
                        if (t12Var != null) {
                            t12Var.m0(1);
                        }
                        eu1Var.K2(0, true);
                        if (z) {
                            eu1Var.S = true;
                            l lVar = eu1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            q57 e0 = q57.e0(eu1Var.U);
                            long j2 = eu1Var.I3;
                            rx1 rx1Var2 = eu1Var.H3;
                            e0.i2(j2, (rx1Var2 == null || !rx1Var2.B4) ? 0L : rx1Var2.c(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : x.l1;
                        eu1Var.a2 = currentTimeMillis;
                        c22 c22Var = eu1Var.c1;
                        if (c22Var != null) {
                            c22Var.b(currentTimeMillis);
                        }
                        eu1Var.m5 = true;
                        eu1Var.t2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mq1(rx1 rx1Var, boolean z, long j) {
        this.b = rx1Var;
        this.c = z;
        this.d = j;
    }
}
