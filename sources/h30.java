// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i30 b;

    public /* synthetic */ h30(i30 i30Var, byte b) {
        this.a = b;
        this.b = i30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i30 i30Var = this.b;
        switch (b) {
            case 0:
                int i = i30Var.w + 1;
                i30Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        pm.i3(this, 2000L);
                        break;
                    }
                } else {
                    d40 d40Var = i30Var.L;
                    d40Var.z2 = -1;
                    d40Var.A2 = MediaController.x().y0.b0;
                    i30Var.x = System.currentTimeMillis();
                    pm.i3(this, 2000L);
                    pm.h3(i30Var.I);
                    break;
                }
                break;
            default:
                d40 d40Var2 = i30Var.L;
                aof aofVar = MediaController.x().m0;
                long U = aofVar == null ? 0L : aofVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = d40Var2.A2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - i30Var.x;
                    i30Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - i30Var.y;
                    int i2 = i30Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    d40Var2.A2 = f2;
                    n57 n57Var = MediaController.x().y0;
                    if (n57Var != null && n57Var.W3()) {
                        d40Var2.S0(n57Var, false);
                    }
                    if (d40Var2.z2 == -1 && i30Var.w > 0) {
                        if (j2 > 200 || d40Var2.A2 == 0.0f) {
                            i30Var.y = currentTimeMillis;
                            if (d40Var2.A2 == 0.0f) {
                                MediaController.x().f0(MediaController.x().y0, 0.0f);
                                aof aofVar2 = MediaController.x().m0;
                                if (aofVar2 != null) {
                                    aofVar2.f0();
                                }
                            } else {
                                MediaController.x().f0(MediaController.x().y0, f2);
                            }
                        }
                        if (i30Var.w > 0 && d40Var2.A2 > 0.0f) {
                            pm.i3(i30Var.I, 16L);
                            break;
                        }
                    }
                } else {
                    i30Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
