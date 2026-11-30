// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p59 b;

    public /* synthetic */ bl1(p59 p59Var, byte b) {
        this.a = b;
        this.b = p59Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        p59 p59Var = this.b;
        switch (b) {
            case 0:
                p59Var.C(false);
                break;
            case 1:
                p59Var.getClass();
                try {
                    ek0 ek0Var = p59Var.C0;
                    if (ek0Var != null) {
                        ek0Var.b();
                    }
                } catch (Throwable unused) {
                }
                hl.d3(p59Var.A0);
                break;
            case 2:
                p59Var.Q = null;
                p59Var.k();
                break;
            case 3:
                p59Var.Y = true;
                if ((!p59Var.l0 && p59Var.X) || (p59Var.R == null && p59Var.S != null)) {
                    p59Var.s();
                }
                p59Var.k();
                break;
            case 4:
                if (!p59Var.m0 && !p59Var.W && p59Var.f() && p59Var.P == null) {
                    p59Var.y0 = true;
                    if (p59.U0 == null) {
                        p59.U0 = new hp3("cache generator queue", true);
                    }
                    ek0.A++;
                    hp3 hp3Var = p59.U0;
                    bl1 bl1Var = new bl1(p59Var, b2);
                    p59Var.P = bl1Var;
                    hp3Var.postRunnable(bl1Var);
                    break;
                }
                break;
            case 5:
                if (p59Var.P != null) {
                    ek0.c();
                    p59Var.P = null;
                }
                p59Var.y0 = false;
                p59Var.k();
                Runnable runnable = p59Var.B0;
                if (runnable != null) {
                    runnable.run();
                    p59Var.B0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = p59Var.e();
                    if (i == 1) {
                        if (p59Var.T != null) {
                            createBitmap = p59Var.T;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(p59Var.b, p59Var.c, p59Var.H ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            p59Var.T = createBitmap;
                            z = false;
                        }
                        int w = p59Var.w(createBitmap, z);
                        if (w == 1) {
                            p59Var.S = createBitmap;
                            p59Var.d();
                        }
                        i = w;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    p59Var.H0 = 0;
                    hl.d3(p59Var.x0);
                } else if (i == 2) {
                    hl.e3(p59Var.w0, p59Var.H0);
                    p59Var.H0 = Math.min((Math.max(p59Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    hl.d3(p59Var.w0);
                }
                CountDownLatch countDownLatch = p59Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                p59Var.h();
                break;
            default:
                p59Var.start();
                break;
        }
    }
}
