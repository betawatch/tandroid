// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v20 b;

    public /* synthetic */ u20(v20 v20Var, byte b) {
        this.a = b;
        this.b = v20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v20 v20Var = this.b;
        switch (b) {
            case 0:
                int i = v20Var.w + 1;
                v20Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        bm.g3(this, 2000L);
                        break;
                    }
                } else {
                    q30 q30Var = v20Var.I;
                    q30Var.w2 = -1;
                    q30Var.x2 = MediaController.z().v0.b0;
                    v20Var.x = System.currentTimeMillis();
                    bm.g3(this, 2000L);
                    bm.f3(v20Var.F);
                    break;
                }
                break;
            default:
                q30 q30Var2 = v20Var.I;
                doc docVar = MediaController.z().j0;
                long U = docVar == null ? 0L : docVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = q30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - v20Var.x;
                    v20Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - v20Var.y;
                    int i2 = v20Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    q30Var2.x2 = f2;
                    pa7 pa7Var = MediaController.z().v0;
                    if (pa7Var != null && pa7Var.J3()) {
                        q30Var2.R0(pa7Var, false);
                    }
                    if (q30Var2.w2 == -1 && v20Var.w > 0) {
                        if (j2 > 200 || q30Var2.x2 == 0.0f) {
                            v20Var.y = currentTimeMillis;
                            if (q30Var2.x2 == 0.0f) {
                                MediaController.z().k0(MediaController.z().v0, 0.0f);
                                doc docVar2 = MediaController.z().j0;
                                if (docVar2 != null) {
                                    docVar2.f0();
                                }
                            } else {
                                MediaController.z().k0(MediaController.z().v0, f2);
                            }
                        }
                        if (v20Var.w > 0 && q30Var2.x2 > 0.0f) {
                            bm.g3(v20Var.F, 16L);
                            break;
                        }
                    }
                } else {
                    v20Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
