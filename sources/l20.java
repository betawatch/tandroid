// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m20 b;

    public /* synthetic */ l20(m20 m20Var, byte b) {
        this.a = b;
        this.b = m20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m20 m20Var = this.b;
        switch (b) {
            case 0:
                int i = m20Var.w + 1;
                m20Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        hm.d3(this, 2000L);
                        break;
                    }
                } else {
                    i30 i30Var = m20Var.I;
                    i30Var.A2 = -1;
                    i30Var.B2 = MediaController.z().v0.b0;
                    m20Var.x = System.currentTimeMillis();
                    hm.d3(this, 2000L);
                    hm.c3(m20Var.F);
                    break;
                }
                break;
            default:
                i30 i30Var2 = m20Var.I;
                mic micVar = MediaController.z().j0;
                long U = micVar == null ? 0L : micVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = i30Var2.B2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - m20Var.x;
                    m20Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - m20Var.y;
                    int i2 = m20Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    i30Var2.B2 = f2;
                    s67 s67Var = MediaController.z().v0;
                    if (s67Var != null && s67Var.I3()) {
                        i30Var2.X0(s67Var, false);
                    }
                    if (i30Var2.A2 == -1 && m20Var.w > 0) {
                        if (j2 > 200 || i30Var2.B2 == 0.0f) {
                            m20Var.y = currentTimeMillis;
                            if (i30Var2.B2 == 0.0f) {
                                MediaController.z().k0(MediaController.z().v0, 0.0f);
                                mic micVar2 = MediaController.z().j0;
                                if (micVar2 != null) {
                                    micVar2.f0();
                                }
                            } else {
                                MediaController.z().k0(MediaController.z().v0, f2);
                            }
                        }
                        if (m20Var.w > 0 && i30Var2.B2 > 0.0f) {
                            hm.d3(m20Var.F, 16L);
                            break;
                        }
                    }
                } else {
                    m20Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
