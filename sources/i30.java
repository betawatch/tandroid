// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j30 b;

    public /* synthetic */ i30(j30 j30Var, byte b) {
        this.a = b;
        this.b = j30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j30 j30Var = this.b;
        switch (b) {
            case 0:
                int i = j30Var.w + 1;
                j30Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        pm.i3(this, 2000L);
                        break;
                    }
                } else {
                    e40 e40Var = j30Var.L;
                    e40Var.z2 = -1;
                    e40Var.A2 = MediaController.x().y0.b0;
                    j30Var.x = System.currentTimeMillis();
                    pm.i3(this, 2000L);
                    pm.h3(j30Var.I);
                    break;
                }
                break;
            default:
                e40 e40Var2 = j30Var.L;
                bof bofVar = MediaController.x().m0;
                long U = bofVar == null ? 0L : bofVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = e40Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - j30Var.x;
                    j30Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - j30Var.y;
                    int i2 = j30Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    e40Var2.A2 = f2;
                    z77 z77Var = MediaController.x().y0;
                    if (z77Var != null && z77Var.W3()) {
                        e40Var2.S0(z77Var, false);
                    }
                    if (e40Var2.z2 == -1 && j30Var.w > 0) {
                        if (j2 > 200 || e40Var2.A2 == 0.0f) {
                            j30Var.y = currentTimeMillis;
                            if (e40Var2.A2 == 0.0f) {
                                MediaController.x().f0(MediaController.x().y0, 0.0f);
                                bof bofVar2 = MediaController.x().m0;
                                if (bofVar2 != null) {
                                    bofVar2.f0();
                                }
                            } else {
                                MediaController.x().f0(MediaController.x().y0, f2);
                            }
                        }
                        if (j30Var.w > 0 && e40Var2.A2 > 0.0f) {
                            pm.i3(j30Var.I, 16L);
                            break;
                        }
                    }
                } else {
                    j30Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
