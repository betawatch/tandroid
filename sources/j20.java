// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k20 b;

    public /* synthetic */ j20(k20 k20Var, byte b) {
        this.a = b;
        this.b = k20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k20 k20Var = this.b;
        switch (b) {
            case 0:
                int i = k20Var.w + 1;
                k20Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        ol.e3(this, 2000L);
                        break;
                    }
                } else {
                    f30 f30Var = k20Var.I;
                    f30Var.w2 = -1;
                    f30Var.x2 = MediaController.y().v0.b0;
                    k20Var.x = System.currentTimeMillis();
                    ol.e3(this, 2000L);
                    ol.d3(k20Var.F);
                    break;
                }
                break;
            default:
                f30 f30Var2 = k20Var.I;
                llc llcVar = MediaController.y().j0;
                long U = llcVar == null ? 0L : llcVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = f30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - k20Var.x;
                    k20Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - k20Var.y;
                    int i2 = k20Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    f30Var2.x2 = f2;
                    s87 s87Var = MediaController.y().v0;
                    if (s87Var != null && s87Var.I3()) {
                        f30Var2.R0(s87Var, false);
                    }
                    if (f30Var2.w2 == -1 && k20Var.w > 0) {
                        if (j2 > 200 || f30Var2.x2 == 0.0f) {
                            k20Var.y = currentTimeMillis;
                            if (f30Var2.x2 == 0.0f) {
                                MediaController.y().j0(MediaController.y().v0, 0.0f);
                                llc llcVar2 = MediaController.y().j0;
                                if (llcVar2 != null) {
                                    llcVar2.f0();
                                }
                            } else {
                                MediaController.y().j0(MediaController.y().v0, f2);
                            }
                        }
                        if (k20Var.w > 0 && f30Var2.x2 > 0.0f) {
                            ol.e3(k20Var.F, 16L);
                            break;
                        }
                    }
                } else {
                    k20Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
