// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class n30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o30 b;

    public /* synthetic */ n30(o30 o30Var, byte b) {
        this.a = b;
        this.b = o30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o30 o30Var = this.b;
        switch (b) {
            case 0:
                int i = o30Var.w + 1;
                o30Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        nm.i3(this, 2000L);
                        break;
                    }
                } else {
                    j40 j40Var = o30Var.L;
                    j40Var.z2 = -1;
                    j40Var.A2 = MediaController.x().y0.b0;
                    o30Var.x = System.currentTimeMillis();
                    nm.i3(this, 2000L);
                    nm.h3(o30Var.I);
                    break;
                }
                break;
            default:
                j40 j40Var2 = o30Var.L;
                ccf ccfVar = MediaController.x().m0;
                long U = ccfVar == null ? 0L : ccfVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = j40Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - o30Var.x;
                    o30Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - o30Var.y;
                    int i2 = o30Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    j40Var2.A2 = f2;
                    xa7 xa7Var = MediaController.x().y0;
                    if (xa7Var != null && xa7Var.V3()) {
                        j40Var2.S0(xa7Var, false);
                    }
                    if (j40Var2.z2 == -1 && o30Var.w > 0) {
                        if (j2 > 200 || j40Var2.A2 == 0.0f) {
                            o30Var.y = currentTimeMillis;
                            if (j40Var2.A2 == 0.0f) {
                                MediaController.x().f0(MediaController.x().y0, 0.0f);
                                ccf ccfVar2 = MediaController.x().m0;
                                if (ccfVar2 != null) {
                                    ccfVar2.f0();
                                }
                            } else {
                                MediaController.x().f0(MediaController.x().y0, f2);
                            }
                        }
                        if (o30Var.w > 0 && j40Var2.A2 > 0.0f) {
                            nm.i3(o30Var.I, 16L);
                            break;
                        }
                    }
                } else {
                    o30Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
