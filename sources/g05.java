// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb9 b;

    public /* synthetic */ g05(eb9 eb9Var, byte b) {
        this.a = b;
        this.b = eb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        eb9 eb9Var = this.b;
        switch (b) {
            case 0:
                eb9Var.D(false);
                break;
            case 1:
                eb9Var.getClass();
                try {
                    ol0 ol0Var = eb9Var.C0;
                    if (ol0Var != null) {
                        ol0Var.c();
                    }
                } catch (Throwable unused) {
                }
                bm.f3(eb9Var.A0);
                break;
            case 2:
                eb9Var.Q = null;
                eb9Var.l();
                break;
            case 3:
                eb9Var.Y = true;
                if ((!eb9Var.l0 && eb9Var.X) || (eb9Var.R == null && eb9Var.S != null)) {
                    eb9Var.t();
                }
                eb9Var.l();
                break;
            case 4:
                if (!eb9Var.m0 && !eb9Var.W && eb9Var.f() && eb9Var.P == null) {
                    eb9Var.y0 = true;
                    if (eb9.U0 == null) {
                        eb9.k();
                    }
                    ol0.A++;
                    ur3 ur3Var = eb9.U0;
                    g05 g05Var = new g05(eb9Var, b2);
                    eb9Var.P = g05Var;
                    ur3Var.postRunnable(g05Var);
                    break;
                }
                break;
            case 5:
                if (eb9Var.P != null) {
                    ol0.d();
                    eb9Var.P = null;
                }
                eb9Var.y0 = false;
                eb9Var.l();
                Runnable runnable = eb9Var.B0;
                if (runnable != null) {
                    runnable.run();
                    eb9Var.B0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = eb9Var.e();
                    if (i == 1) {
                        if (eb9Var.T != null) {
                            createBitmap = eb9Var.T;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(eb9Var.b, eb9Var.c, eb9Var.H ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            eb9Var.T = createBitmap;
                            z = false;
                        }
                        int x = eb9Var.x(createBitmap, z);
                        if (x == 1) {
                            eb9Var.S = createBitmap;
                            eb9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    eb9Var.H0 = 0;
                    bm.f3(eb9Var.x0);
                } else if (i == 2) {
                    bm.g3(eb9Var.w0, eb9Var.H0);
                    eb9Var.H0 = Math.min((Math.max(eb9Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    bm.f3(eb9Var.w0);
                }
                CountDownLatch countDownLatch = eb9Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                eb9Var.h();
                break;
            default:
                eb9Var.start();
                break;
        }
    }
}
