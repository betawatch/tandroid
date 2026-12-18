// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e30 b;

    public /* synthetic */ d30(e30 e30Var, byte b) {
        this.a = b;
        this.b = e30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e30 e30Var = this.b;
        switch (b) {
            case 0:
                int i = e30Var.w + 1;
                e30Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        cm.g3(this, 2000L);
                        break;
                    }
                } else {
                    z30 z30Var = e30Var.L;
                    z30Var.z2 = -1;
                    z30Var.A2 = MediaController.x().y0.b0;
                    e30Var.x = System.currentTimeMillis();
                    cm.g3(this, 2000L);
                    cm.f3(e30Var.I);
                    break;
                }
                break;
            default:
                z30 z30Var2 = e30Var.L;
                b0d b0dVar = MediaController.x().m0;
                long U = b0dVar == null ? 0L : b0dVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = z30Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - e30Var.x;
                    e30Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - e30Var.y;
                    int i2 = e30Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    z30Var2.A2 = f2;
                    ug7 ug7Var = MediaController.x().y0;
                    if (ug7Var != null && ug7Var.N3()) {
                        z30Var2.R0(ug7Var, false);
                    }
                    if (z30Var2.z2 == -1 && e30Var.w > 0) {
                        if (j2 > 200 || z30Var2.A2 == 0.0f) {
                            e30Var.y = currentTimeMillis;
                            if (z30Var2.A2 == 0.0f) {
                                MediaController.x().f0(MediaController.x().y0, 0.0f);
                                b0d b0dVar2 = MediaController.x().m0;
                                if (b0dVar2 != null) {
                                    b0dVar2.f0();
                                }
                            } else {
                                MediaController.x().f0(MediaController.x().y0, f2);
                            }
                        }
                        if (e30Var.w > 0 && z30Var2.A2 > 0.0f) {
                            cm.g3(e30Var.I, 16L);
                            break;
                        }
                    }
                } else {
                    e30Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
