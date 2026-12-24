// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sq1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ sq1(yx1 yx1Var, long j, boolean z) {
        this.b = yx1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.w9(j, z);
                break;
            default:
                lu1 lu1Var = yx1Var.e0;
                if (lu1Var != null) {
                    MediaController x = MediaController.x();
                    if (!lu1Var.Q2 && !lu1Var.x3 && x.I() && !x.J() && x.i1 == lu1Var.y3) {
                        lu1Var.g1 = false;
                        c02 c02Var = lu1Var.f1;
                        if (c02Var != null) {
                            c02Var.j(m22.a, false);
                        }
                        lu1Var.A4 = true;
                        lu1Var.x3 = true;
                        a22 a22Var = lu1Var.R3;
                        if (a22Var != null) {
                            a22Var.v0(1);
                        }
                        lu1Var.K2(0, true);
                        if (z) {
                            lu1Var.S = true;
                            l lVar = lu1Var.G2;
                            if (lVar != null) {
                                lVar.H.f(1, true, false);
                            }
                            x57 e0 = x57.e0(lu1Var.U);
                            long j2 = lu1Var.I3;
                            yx1 yx1Var2 = lu1Var.H3;
                            e0.i2(j2, (yx1Var2 == null || !yx1Var2.B4) ? 0L : yx1Var2.c(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : x.l1;
                        lu1Var.a2 = currentTimeMillis;
                        j22 j22Var = lu1Var.c1;
                        if (j22Var != null) {
                            j22Var.b(currentTimeMillis);
                        }
                        lu1Var.m5 = true;
                        lu1Var.t2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sq1(yx1 yx1Var, boolean z, long j) {
        this.b = yx1Var;
        this.c = z;
        this.d = j;
    }
}
