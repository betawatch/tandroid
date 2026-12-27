// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d40 b;

    public /* synthetic */ c40(d40 d40Var, byte b) {
        this.a = b;
        this.b = d40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d40 d40Var = this.b;
        switch (b) {
            case 0:
                int i = d40Var.w + 1;
                d40Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        an.i3(this, 2000L);
                        break;
                    }
                } else {
                    y40 y40Var = d40Var.L;
                    y40Var.z2 = -1;
                    y40Var.A2 = MediaController.x().y0.b0;
                    d40Var.x = System.currentTimeMillis();
                    an.i3(this, 2000L);
                    an.h3(d40Var.I);
                    break;
                }
                break;
            default:
                y40 y40Var2 = d40Var.L;
                rle rleVar = MediaController.x().m0;
                long U = rleVar == null ? 0L : rleVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = y40Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - d40Var.x;
                    d40Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - d40Var.y;
                    int i2 = d40Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    y40Var2.A2 = f2;
                    vh7 vh7Var = MediaController.x().y0;
                    if (vh7Var != null && vh7Var.U3()) {
                        y40Var2.S0(vh7Var, false);
                    }
                    if (y40Var2.z2 == -1 && d40Var.w > 0) {
                        if (j2 > 200 || y40Var2.A2 == 0.0f) {
                            d40Var.y = currentTimeMillis;
                            if (y40Var2.A2 == 0.0f) {
                                MediaController.x().f0(MediaController.x().y0, 0.0f);
                                rle rleVar2 = MediaController.x().m0;
                                if (rleVar2 != null) {
                                    rleVar2.f0();
                                }
                            } else {
                                MediaController.x().f0(MediaController.x().y0, f2);
                            }
                        }
                        if (d40Var.w > 0 && y40Var2.A2 > 0.0f) {
                            an.i3(d40Var.I, 16L);
                            break;
                        }
                    }
                } else {
                    d40Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
