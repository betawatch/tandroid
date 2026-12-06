// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ cp1(gw1 gw1Var, long j, boolean z) {
        this.b = gw1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.p9(j, z);
                break;
            default:
                ts1 ts1Var = gw1Var.a0;
                if (ts1Var != null) {
                    MediaController z2 = MediaController.z();
                    if (!ts1Var.N2 && !ts1Var.u3 && z2.I() && !z2.J() && z2.h1 == ts1Var.v3) {
                        ts1Var.d1 = false;
                        gy1 gy1Var = ts1Var.c1;
                        if (gy1Var != null) {
                            gy1Var.j(m02.a, false);
                        }
                        ts1Var.x4 = true;
                        ts1Var.u3 = true;
                        e02 e02Var = ts1Var.O3;
                        if (e02Var != null) {
                            e02Var.C0(1);
                        }
                        ts1Var.B2(0, true);
                        if (z) {
                            ts1Var.P = true;
                            l lVar = ts1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            yw6 d0 = yw6.d0(ts1Var.R);
                            long j2 = ts1Var.F3;
                            gw1 gw1Var2 = ts1Var.E3;
                            d0.h2(j2, (gw1Var2 == null || !gw1Var2.x4) ? 0L : gw1Var2.c(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : z2.l1;
                        ts1Var.X1 = currentTimeMillis;
                        k02 k02Var = ts1Var.Z0;
                        if (k02Var != null) {
                            k02Var.a(currentTimeMillis);
                        }
                        ts1Var.j5 = true;
                        ts1Var.m2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ cp1(gw1 gw1Var, boolean z, long j) {
        this.b = gw1Var;
        this.c = z;
        this.d = j;
    }
}
