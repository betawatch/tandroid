// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m10 b;

    public /* synthetic */ l10(m10 m10Var, byte b) {
        this.a = b;
        this.b = m10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m10 m10Var = this.b;
        switch (b) {
            case 0:
                int i = m10Var.w + 1;
                m10Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        hl.e3(this, 2000L);
                        break;
                    }
                } else {
                    i20 i20Var = m10Var.I;
                    i20Var.A2 = -1;
                    i20Var.B2 = MediaController.z().v0.b0;
                    m10Var.x = System.currentTimeMillis();
                    hl.e3(this, 2000L);
                    hl.d3(m10Var.F);
                    break;
                }
                break;
            default:
                i20 i20Var2 = m10Var.I;
                jjc jjcVar = MediaController.z().j0;
                long U = jjcVar == null ? 0L : jjcVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = i20Var2.B2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - m10Var.x;
                    m10Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - m10Var.y;
                    int i2 = m10Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    i20Var2.B2 = f2;
                    a77 a77Var = MediaController.z().v0;
                    if (a77Var != null && a77Var.I3()) {
                        i20Var2.X0(a77Var, false);
                    }
                    if (i20Var2.A2 == -1 && m10Var.w > 0) {
                        if (j2 > 200 || i20Var2.B2 == 0.0f) {
                            m10Var.y = currentTimeMillis;
                            if (i20Var2.B2 == 0.0f) {
                                MediaController.z().k0(MediaController.z().v0, 0.0f);
                                jjc jjcVar2 = MediaController.z().j0;
                                if (jjcVar2 != null) {
                                    jjcVar2.f0();
                                }
                            } else {
                                MediaController.z().k0(MediaController.z().v0, f2);
                            }
                        }
                        if (m10Var.w > 0 && i20Var2.B2 > 0.0f) {
                            hl.e3(m10Var.F, 16L);
                            break;
                        }
                    }
                } else {
                    m10Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
