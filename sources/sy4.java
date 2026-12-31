// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a79 b;

    public /* synthetic */ sy4(a79 a79Var, byte b) {
        this.a = b;
        this.b = a79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        a79 a79Var = this.b;
        switch (b) {
            case 0:
                a79Var.D(false);
                break;
            case 1:
                a79Var.getClass();
                try {
                    zl0 zl0Var = a79Var.D0;
                    if (zl0Var != null) {
                        zl0Var.c();
                    }
                } catch (Throwable unused) {
                }
                pm.h3(a79Var.B0);
                break;
            case 2:
                a79Var.T = null;
                a79Var.l();
                break;
            case 3:
                a79Var.b0 = true;
                if ((!a79Var.m0 && a79Var.a0) || (a79Var.U == null && a79Var.V != null)) {
                    a79Var.t();
                }
                a79Var.l();
                break;
            case 4:
                if (!a79Var.n0 && !a79Var.Z && a79Var.f() && a79Var.S == null) {
                    a79Var.z0 = true;
                    if (a79.V0 == null) {
                        a79.k();
                    }
                    zl0.A++;
                    uq3 uq3Var = a79.V0;
                    sy4 sy4Var = new sy4(a79Var, b2);
                    a79Var.S = sy4Var;
                    uq3Var.postRunnable(sy4Var);
                    break;
                }
                break;
            case 5:
                if (a79Var.S != null) {
                    zl0.d();
                    a79Var.S = null;
                }
                a79Var.z0 = false;
                a79Var.l();
                Runnable runnable = a79Var.C0;
                if (runnable != null) {
                    runnable.run();
                    a79Var.C0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = a79Var.e();
                    if (i == 1) {
                        if (a79Var.W != null) {
                            createBitmap = a79Var.W;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(a79Var.b, a79Var.c, a79Var.K ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            a79Var.W = createBitmap;
                            z = false;
                        }
                        int x = a79Var.x(createBitmap, z);
                        if (x == 1) {
                            a79Var.V = createBitmap;
                            a79Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    a79Var.I0 = 0;
                    pm.h3(a79Var.y0);
                } else if (i == 2) {
                    pm.i3(a79Var.x0, a79Var.I0);
                    a79Var.I0 = Math.min((Math.max(a79Var.I0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    pm.h3(a79Var.x0);
                }
                CountDownLatch countDownLatch = a79Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                a79Var.h();
                break;
            default:
                a79Var.start();
                break;
        }
    }
}
