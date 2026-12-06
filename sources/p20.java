// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q20 b;

    public /* synthetic */ p20(q20 q20Var, byte b) {
        this.a = b;
        this.b = q20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q20 q20Var = this.b;
        switch (b) {
            case 0:
                int i = q20Var.w + 1;
                q20Var.w = i;
                if (i != 1) {
                    if (i == 2) {
                        ul.f3(this, 2000L);
                        break;
                    }
                } else {
                    l30 l30Var = q20Var.I;
                    l30Var.w2 = -1;
                    l30Var.x2 = MediaController.z().v0.b0;
                    q20Var.x = System.currentTimeMillis();
                    ul.f3(this, 2000L);
                    ul.e3(q20Var.F);
                    break;
                }
                break;
            default:
                l30 l30Var2 = q20Var.I;
                inc incVar = MediaController.z().j0;
                long U = incVar == null ? 0L : incVar.U();
                if (U != 0 && U != -9223372036854775807L) {
                    float f = l30Var2.x2;
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - q20Var.x;
                    q20Var.x = currentTimeMillis;
                    long j2 = currentTimeMillis - q20Var.y;
                    int i2 = q20Var.w;
                    float f2 = ((long) ((f * r2) - (j * (i2 == 1 ? 3L : i2 == 2 ? 6L : 12L)))) / U;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    l30Var2.x2 = f2;
                    k97 k97Var = MediaController.z().v0;
                    if (k97Var != null && k97Var.J3()) {
                        l30Var2.R0(k97Var, false);
                    }
                    if (l30Var2.w2 == -1 && q20Var.w > 0) {
                        if (j2 > 200 || l30Var2.x2 == 0.0f) {
                            q20Var.y = currentTimeMillis;
                            if (l30Var2.x2 == 0.0f) {
                                MediaController.z().k0(MediaController.z().v0, 0.0f);
                                inc incVar2 = MediaController.z().j0;
                                if (incVar2 != null) {
                                    incVar2.f0();
                                }
                            } else {
                                MediaController.z().k0(MediaController.z().v0, f2);
                            }
                        }
                        if (q20Var.w > 0 && l30Var2.x2 > 0.0f) {
                            ul.f3(q20Var.F, 16L);
                            break;
                        }
                    }
                } else {
                    q20Var.x = System.currentTimeMillis();
                    break;
                }
                break;
        }
    }
}
