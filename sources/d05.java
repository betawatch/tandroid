// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab9 b;

    public /* synthetic */ d05(ab9 ab9Var, byte b) {
        this.a = b;
        this.b = ab9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        ab9 ab9Var = this.b;
        switch (b) {
            case 0:
                ab9Var.D(false);
                break;
            case 1:
                ab9Var.getClass();
                try {
                    ol0 ol0Var = ab9Var.C0;
                    if (ol0Var != null) {
                        ol0Var.c();
                    }
                } catch (Throwable unused) {
                }
                bm.f3(ab9Var.A0);
                break;
            case 2:
                ab9Var.Q = null;
                ab9Var.l();
                break;
            case 3:
                ab9Var.Y = true;
                if ((!ab9Var.l0 && ab9Var.X) || (ab9Var.R == null && ab9Var.S != null)) {
                    ab9Var.t();
                }
                ab9Var.l();
                break;
            case 4:
                if (!ab9Var.m0 && !ab9Var.W && ab9Var.f() && ab9Var.P == null) {
                    ab9Var.y0 = true;
                    if (ab9.U0 == null) {
                        ab9.k();
                    }
                    ol0.A++;
                    rr3 rr3Var = ab9.U0;
                    d05 d05Var = new d05(ab9Var, b2);
                    ab9Var.P = d05Var;
                    rr3Var.postRunnable(d05Var);
                    break;
                }
                break;
            case 5:
                if (ab9Var.P != null) {
                    ol0.d();
                    ab9Var.P = null;
                }
                ab9Var.y0 = false;
                ab9Var.l();
                Runnable runnable = ab9Var.B0;
                if (runnable != null) {
                    runnable.run();
                    ab9Var.B0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = ab9Var.e();
                    if (i == 1) {
                        if (ab9Var.T != null) {
                            createBitmap = ab9Var.T;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(ab9Var.b, ab9Var.c, ab9Var.H ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            ab9Var.T = createBitmap;
                            z = false;
                        }
                        int x = ab9Var.x(createBitmap, z);
                        if (x == 1) {
                            ab9Var.S = createBitmap;
                            ab9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    ab9Var.H0 = 0;
                    bm.f3(ab9Var.x0);
                } else if (i == 2) {
                    bm.g3(ab9Var.w0, ab9Var.H0);
                    ab9Var.H0 = Math.min((Math.max(ab9Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    bm.f3(ab9Var.w0);
                }
                CountDownLatch countDownLatch = ab9Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                ab9Var.h();
                break;
            default:
                ab9Var.start();
                break;
        }
    }
}
