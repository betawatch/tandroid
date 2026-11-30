// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ nn1(cv1 cv1Var, long j, boolean z) {
        this.b = cv1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.o9(j, z);
                break;
            default:
                pr1 pr1Var = cv1Var.a0;
                if (pr1Var != null) {
                    MediaController z2 = MediaController.z();
                    if (!pr1Var.N2 && !pr1Var.u3 && z2.I() && !z2.J() && z2.h1 == pr1Var.v3) {
                        pr1Var.d1 = false;
                        cx1 cx1Var = pr1Var.c1;
                        if (cx1Var != null) {
                            cx1Var.j(jz1.a, false);
                        }
                        pr1Var.x4 = true;
                        pr1Var.u3 = true;
                        az1 az1Var = pr1Var.O3;
                        if (az1Var != null) {
                            az1Var.z0(1);
                        }
                        pr1Var.D2(0, true);
                        if (z) {
                            pr1Var.P = true;
                            l lVar = pr1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            qu6 d0 = qu6.d0(pr1Var.R);
                            long j2 = pr1Var.F3;
                            cv1 cv1Var2 = pr1Var.E3;
                            d0.h2(j2, (cv1Var2 == null || !cv1Var2.x4) ? 0L : cv1Var2.c(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : z2.l1;
                        pr1Var.X1 = currentTimeMillis;
                        hz1 hz1Var = pr1Var.Z0;
                        if (hz1Var != null) {
                            hz1Var.a(currentTimeMillis);
                        }
                        pr1Var.j5 = true;
                        pr1Var.o2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ nn1(cv1 cv1Var, boolean z, long j) {
        this.b = cv1Var;
        this.c = z;
        this.d = j;
    }
}
