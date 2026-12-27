// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qi9 b;

    public /* synthetic */ h55(qi9 qi9Var, byte b) {
        this.a = b;
        this.b = qi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        qi9 qi9Var = this.b;
        switch (b) {
            case 0:
                qi9Var.D(false);
                break;
            case 1:
                qi9Var.getClass();
                try {
                    bn0 bn0Var = qi9Var.D0;
                    if (bn0Var != null) {
                        bn0Var.c();
                    }
                } catch (Throwable unused) {
                }
                an.h3(qi9Var.B0);
                break;
            case 2:
                qi9Var.T = null;
                qi9Var.l();
                break;
            case 3:
                qi9Var.b0 = true;
                if ((!qi9Var.m0 && qi9Var.a0) || (qi9Var.U == null && qi9Var.V != null)) {
                    qi9Var.t();
                }
                qi9Var.l();
                break;
            case 4:
                if (!qi9Var.n0 && !qi9Var.Z && qi9Var.f() && qi9Var.S == null) {
                    qi9Var.z0 = true;
                    if (qi9.V0 == null) {
                        qi9.k();
                    }
                    bn0.A++;
                    jv3 jv3Var = qi9.V0;
                    h55 h55Var = new h55(qi9Var, b2);
                    qi9Var.S = h55Var;
                    jv3Var.postRunnable(h55Var);
                    break;
                }
                break;
            case 5:
                if (qi9Var.S != null) {
                    bn0.d();
                    qi9Var.S = null;
                }
                qi9Var.z0 = false;
                qi9Var.l();
                Runnable runnable = qi9Var.C0;
                if (runnable != null) {
                    runnable.run();
                    qi9Var.C0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = qi9Var.e();
                    if (i == 1) {
                        if (qi9Var.W != null) {
                            createBitmap = qi9Var.W;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(qi9Var.b, qi9Var.c, qi9Var.K ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            qi9Var.W = createBitmap;
                            z = false;
                        }
                        int x = qi9Var.x(createBitmap, z);
                        if (x == 1) {
                            qi9Var.V = createBitmap;
                            qi9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    qi9Var.I0 = 0;
                    an.h3(qi9Var.y0);
                } else if (i == 2) {
                    an.i3(qi9Var.x0, qi9Var.I0);
                    qi9Var.I0 = Math.min((Math.max(qi9Var.I0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    an.h3(qi9Var.x0);
                }
                CountDownLatch countDownLatch = qi9Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                qi9Var.h();
                break;
            default:
                qi9Var.start();
                break;
        }
    }
}
