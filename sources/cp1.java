// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ cp1(yv1 yv1Var, long j, boolean z) {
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
                ts1 ts1Var = yv1Var.e0;
                if (ts1Var != null) {
                    MediaController x = MediaController.x();
                    if (!ts1Var.Q2 && !ts1Var.x3 && x.I() && !x.J() && x.i1 == ts1Var.y3) {
                        ts1Var.g1 = false;
                        by1 by1Var = ts1Var.f1;
                        if (by1Var != null) {
                            by1Var.j(l02.a, false);
                        }
                        ts1Var.A4 = true;
                        ts1Var.x3 = true;
                        zz1 zz1Var = ts1Var.R3;
                        if (zz1Var != null) {
                            zz1Var.f0(1);
                        }
                        ts1Var.K2(0, true);
                        if (z) {
                            ts1Var.S = true;
                            l lVar = ts1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            zz6 e0 = zz6.e0(ts1Var.U);
                            long j2 = ts1Var.I3;
                            yv1 yv1Var2 = ts1Var.H3;
                            e0.i2(j2, (yv1Var2 == null || !yv1Var2.B4) ? 0L : yv1Var2.b(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : x.l1;
                        ts1Var.a2 = currentTimeMillis;
                        i02 i02Var = ts1Var.c1;
                        if (i02Var != null) {
                            i02Var.b(currentTimeMillis);
                        }
                        ts1Var.m5 = true;
                        ts1Var.t2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ cp1(yv1 yv1Var, boolean z, long j) {
        this.b = yv1Var;
        this.c = z;
        this.d = j;
    }
}
