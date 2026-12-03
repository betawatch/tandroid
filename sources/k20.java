// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class k20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l20 b;

    public /* synthetic */ k20(l20 l20Var, byte b) {
        this.a = b;
        this.b = l20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l20 l20Var = this.b;
        switch (b) {
            case 0:
                int i = l20Var.w + 1;
                l20Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        pl.f3(this, 2000L);
                        break;
                    }
                } else {
                    g30 g30Var = l20Var.I;
                    g30Var.w2 = -1;
                    g30Var.x2 = MediaController.z().v0.b0;
                    l20Var.x = System.currentTimeMillis();
                    pl.f3(this, 2000L);
                    pl.e3(l20Var.F);
                    break;
                }
                break;
            default:
                g30 g30Var2 = l20Var.I;
                mlc mlcVar = MediaController.z().j0;
                long U = mlcVar == null ? 0L : mlcVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = g30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - l20Var.x;
                    l20Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - l20Var.y;
                    int i2 = l20Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    g30Var2.x2 = f2;
                    u87 u87Var = MediaController.z().v0;
                    if (u87Var != null && u87Var.J3()) {
                        g30Var2.R0(u87Var, false);
                    }
                    if (g30Var2.w2 == -1 && l20Var.w > 0) {
                        if (j2 > 200 || g30Var2.x2 == 0.0f) {
                            l20Var.y = currentTimeMillis;
                            if (g30Var2.x2 == 0.0f) {
                                MediaController.z().k0(MediaController.z().v0, 0.0f);
                                mlc mlcVar2 = MediaController.z().j0;
                                if (mlcVar2 != null) {
                                    mlcVar2.f0();
                                }
                            } else {
                                MediaController.z().k0(MediaController.z().v0, f2);
                            }
                        }
                        if (l20Var.w > 0 && g30Var2.x2 > 0.0f) {
                            pl.f3(l20Var.F, 16L);
                            break;
                        }
                    }
                } else {
                    l20Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
