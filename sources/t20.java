// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class t20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u20 b;

    public /* synthetic */ t20(u20 u20Var, byte b) {
        this.a = b;
        this.b = u20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u20 u20Var = this.b;
        switch (b) {
            case 0:
                int i = u20Var.w + 1;
                u20Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        bm.h3(this, 2000L);
                        break;
                    }
                } else {
                    p30 p30Var = u20Var.I;
                    p30Var.w2 = -1;
                    p30Var.x2 = MediaController.y().v0.b0;
                    u20Var.x = System.currentTimeMillis();
                    bm.h3(this, 2000L);
                    bm.g3(u20Var.F);
                    break;
                }
                break;
            default:
                p30 p30Var2 = u20Var.I;
                ctc ctcVar = MediaController.y().j0;
                long U = ctcVar == null ? 0L : ctcVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = p30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - u20Var.x;
                    u20Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - u20Var.y;
                    int i2 = u20Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    p30Var2.x2 = f2;
                    fc7 fc7Var = MediaController.y().v0;
                    if (fc7Var != null && fc7Var.S3()) {
                        p30Var2.S0(fc7Var, false);
                    }
                    if (p30Var2.w2 == -1 && u20Var.w > 0) {
                        if (j2 > 200 || p30Var2.x2 == 0.0f) {
                            u20Var.y = currentTimeMillis;
                            if (p30Var2.x2 == 0.0f) {
                                MediaController.y().f0(MediaController.y().v0, 0.0f);
                                ctc ctcVar2 = MediaController.y().j0;
                                if (ctcVar2 != null) {
                                    ctcVar2.f0();
                                }
                            } else {
                                MediaController.y().f0(MediaController.y().v0, f2);
                            }
                        }
                        if (u20Var.w > 0 && p30Var2.x2 > 0.0f) {
                            bm.h3(u20Var.F, 16L);
                            break;
                        }
                    }
                } else {
                    u20Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
