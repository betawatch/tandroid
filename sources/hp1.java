// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ hp1(kw1 kw1Var, long j, boolean z) {
        this.b = kw1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.p9(j, z);
                break;
            default:
                ys1 ys1Var = kw1Var.a0;
                if (ys1Var != null) {
                    MediaController z2 = MediaController.z();
                    if (!ys1Var.N2 && !ys1Var.u3 && z2.I() && !z2.J() && z2.h1 == ys1Var.v3) {
                        ys1Var.d1 = false;
                        ly1 ly1Var = ys1Var.c1;
                        if (ly1Var != null) {
                            ly1Var.j(q02.a, false);
                        }
                        ys1Var.x4 = true;
                        ys1Var.u3 = true;
                        i02 i02Var = ys1Var.O3;
                        if (i02Var != null) {
                            i02Var.A0(1);
                        }
                        ys1Var.B2(0, true);
                        if (z) {
                            ys1Var.P = true;
                            l lVar = ys1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            dy6 d0 = dy6.d0(ys1Var.R);
                            long j2 = ys1Var.F3;
                            kw1 kw1Var2 = ys1Var.E3;
                            d0.h2(j2, (kw1Var2 == null || !kw1Var2.x4) ? 0L : kw1Var2.c(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : z2.l1;
                        ys1Var.X1 = currentTimeMillis;
                        o02 o02Var = ys1Var.Z0;
                        if (o02Var != null) {
                            o02Var.a(currentTimeMillis);
                        }
                        ys1Var.j5 = true;
                        ys1Var.m2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hp1(kw1 kw1Var, boolean z, long j) {
        this.b = kw1Var;
        this.c = z;
        this.d = j;
    }
}
