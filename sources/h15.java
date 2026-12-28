// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa9 b;

    public /* synthetic */ h15(pa9 pa9Var, byte b) {
        this.a = b;
        this.b = pa9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        pa9 pa9Var = this.b;
        switch (b) {
            case 0:
                pa9Var.D(false);
                break;
            case 1:
                pa9Var.getClass();
                try {
                    fm0 fm0Var = pa9Var.D0;
                    if (fm0Var != null) {
                        fm0Var.c();
                    }
                } catch (Throwable unused) {
                }
                nm.h3(pa9Var.B0);
                break;
            case 2:
                pa9Var.T = null;
                pa9Var.l();
                break;
            case 3:
                pa9Var.b0 = true;
                if ((!pa9Var.m0 && pa9Var.a0) || (pa9Var.U == null && pa9Var.V != null)) {
                    pa9Var.t();
                }
                pa9Var.l();
                break;
            case 4:
                if (!pa9Var.n0 && !pa9Var.Z && pa9Var.f() && pa9Var.S == null) {
                    pa9Var.z0 = true;
                    if (pa9.V0 == null) {
                        pa9.k();
                    }
                    fm0.A++;
                    js3 js3Var = pa9.V0;
                    h15 h15Var = new h15(pa9Var, b2);
                    pa9Var.S = h15Var;
                    js3Var.postRunnable(h15Var);
                    break;
                }
                break;
            case 5:
                if (pa9Var.S != null) {
                    fm0.d();
                    pa9Var.S = null;
                }
                pa9Var.z0 = false;
                pa9Var.l();
                Runnable runnable = pa9Var.C0;
                if (runnable != null) {
                    runnable.run();
                    pa9Var.C0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = pa9Var.e();
                    if (i == 1) {
                        if (pa9Var.W != null) {
                            createBitmap = pa9Var.W;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(pa9Var.b, pa9Var.c, pa9Var.K ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            pa9Var.W = createBitmap;
                            z = false;
                        }
                        int x = pa9Var.x(createBitmap, z);
                        if (x == 1) {
                            pa9Var.V = createBitmap;
                            pa9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    pa9Var.I0 = 0;
                    nm.h3(pa9Var.y0);
                } else if (i == 2) {
                    nm.i3(pa9Var.x0, pa9Var.I0);
                    pa9Var.I0 = Math.min((Math.max(pa9Var.I0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    nm.h3(pa9Var.x0);
                }
                CountDownLatch countDownLatch = pa9Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                pa9Var.h();
                break;
            default:
                pa9Var.start();
                break;
        }
    }
}
