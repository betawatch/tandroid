// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f40 b;

    public /* synthetic */ e40(f40 f40Var, byte b) {
        this.a = b;
        this.b = f40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f40 f40Var = this.b;
        switch (b) {
            case 0:
                int i = f40Var.w + 1;
                f40Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        cn.h3(this, 2000L);
                        break;
                    }
                } else {
                    a50 a50Var = f40Var.L;
                    a50Var.z2 = -1;
                    a50Var.A2 = MediaController.x().y0.b0;
                    f40Var.x = System.currentTimeMillis();
                    cn.h3(this, 2000L);
                    cn.g3(f40Var.I);
                    break;
                }
                break;
            default:
                a50 a50Var2 = f40Var.L;
                a1d a1dVar = MediaController.x().m0;
                long U = a1dVar == null ? 0L : a1dVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = a50Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - f40Var.x;
                    f40Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - f40Var.y;
                    int i2 = f40Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    a50Var2.A2 = f2;
                    qh7 qh7Var = MediaController.x().y0;
                    if (qh7Var != null && qh7Var.U3()) {
                        a50Var2.S0(qh7Var, false);
                    }
                    if (a50Var2.z2 == -1 && f40Var.w > 0) {
                        if (j2 > 200 || a50Var2.A2 == 0.0f) {
                            f40Var.y = currentTimeMillis;
                            if (a50Var2.A2 == 0.0f) {
                                MediaController.x().f0(MediaController.x().y0, 0.0f);
                                a1d a1dVar2 = MediaController.x().m0;
                                if (a1dVar2 != null) {
                                    a1dVar2.f0();
                                }
                            } else {
                                MediaController.x().f0(MediaController.x().y0, f2);
                            }
                        }
                        if (f40Var.w > 0 && a50Var2.A2 > 0.0f) {
                            cn.h3(f40Var.I, 16L);
                            break;
                        }
                    }
                } else {
                    f40Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
