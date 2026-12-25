// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class l55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi9 b;

    public /* synthetic */ l55(vi9 vi9Var, byte b) {
        this.a = b;
        this.b = vi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        vi9 vi9Var = this.b;
        switch (b) {
            case 0:
                vi9Var.D(false);
                break;
            case 1:
                vi9Var.getClass();
                try {
                    en0 en0Var = vi9Var.D0;
                    if (en0Var != null) {
                        en0Var.c();
                    }
                } catch (Throwable unused) {
                }
                cn.g3(vi9Var.B0);
                break;
            case 2:
                vi9Var.T = null;
                vi9Var.l();
                break;
            case 3:
                vi9Var.b0 = true;
                if ((!vi9Var.m0 && vi9Var.a0) || (vi9Var.U == null && vi9Var.V != null)) {
                    vi9Var.t();
                }
                vi9Var.l();
                break;
            case 4:
                if (!vi9Var.n0 && !vi9Var.Z && vi9Var.f() && vi9Var.S == null) {
                    vi9Var.z0 = true;
                    if (vi9.V0 == null) {
                        vi9.k();
                    }
                    en0.A++;
                    ov3 ov3Var = vi9.V0;
                    l55 l55Var = new l55(vi9Var, b2);
                    vi9Var.S = l55Var;
                    ov3Var.postRunnable(l55Var);
                    break;
                }
                break;
            case 5:
                if (vi9Var.S != null) {
                    en0.d();
                    vi9Var.S = null;
                }
                vi9Var.z0 = false;
                vi9Var.l();
                Runnable runnable = vi9Var.C0;
                if (runnable != null) {
                    runnable.run();
                    vi9Var.C0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = vi9Var.e();
                    if (i == 1) {
                        if (vi9Var.W != null) {
                            createBitmap = vi9Var.W;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(vi9Var.b, vi9Var.c, vi9Var.K ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            vi9Var.W = createBitmap;
                            z = false;
                        }
                        int x = vi9Var.x(createBitmap, z);
                        if (x == 1) {
                            vi9Var.V = createBitmap;
                            vi9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    vi9Var.I0 = 0;
                    cn.g3(vi9Var.y0);
                } else if (i == 2) {
                    cn.h3(vi9Var.x0, vi9Var.I0);
                    vi9Var.I0 = Math.min((Math.max(vi9Var.I0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    cn.g3(vi9Var.x0);
                }
                CountDownLatch countDownLatch = vi9Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                vi9Var.h();
                break;
            default:
                vi9Var.start();
                break;
        }
    }
}
