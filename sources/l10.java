// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                        gl.e3(this, 2000L);
                        break;
                    }
                } else {
                    i20 i20Var = m10Var.I;
                    i20Var.A2 = -1;
                    i20Var.B2 = MediaController.z().v0.b0;
                    m10Var.x = System.currentTimeMillis();
                    gl.e3(this, 2000L);
                    gl.d3(m10Var.F);
                    break;
                }
                break;
            default:
                i20 i20Var2 = m10Var.I;
                bic bicVar = MediaController.z().j0;
                long U = bicVar == null ? 0L : bicVar.U();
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
                    y57 y57Var = MediaController.z().v0;
                    if (y57Var != null && y57Var.I3()) {
                        i20Var2.X0(y57Var, false);
                    }
                    if (i20Var2.A2 == -1 && m10Var.w > 0) {
                        if (j2 > 200 || i20Var2.B2 == 0.0f) {
                            m10Var.y = currentTimeMillis;
                            if (i20Var2.B2 == 0.0f) {
                                MediaController.z().l0(MediaController.z().v0, 0.0f);
                                bic bicVar2 = MediaController.z().j0;
                                if (bicVar2 != null) {
                                    bicVar2.f0();
                                }
                            } else {
                                MediaController.z().l0(MediaController.z().v0, f2);
                            }
                        }
                        if (m10Var.w > 0 && i20Var2.B2 > 0.0f) {
                            gl.e3(m10Var.F, 16L);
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
