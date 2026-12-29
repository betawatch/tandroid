// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class i15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic9 b;

    public /* synthetic */ i15(ic9 ic9Var, byte b) {
        this.a = b;
        this.b = ic9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        ic9 ic9Var = this.b;
        switch (b) {
            case 0:
                ic9Var.D(false);
                break;
            case 1:
                ic9Var.getClass();
                try {
                    fm0 fm0Var = ic9Var.D0;
                    if (fm0Var != null) {
                        fm0Var.c();
                    }
                } catch (Throwable unused) {
                }
                nm.h3(ic9Var.B0);
                break;
            case 2:
                ic9Var.T = null;
                ic9Var.l();
                break;
            case 3:
                ic9Var.b0 = true;
                if ((!ic9Var.m0 && ic9Var.a0) || (ic9Var.U == null && ic9Var.V != null)) {
                    ic9Var.t();
                }
                ic9Var.l();
                break;
            case 4:
                if (!ic9Var.n0 && !ic9Var.Z && ic9Var.f() && ic9Var.S == null) {
                    ic9Var.z0 = true;
                    if (ic9.V0 == null) {
                        ic9.k();
                    }
                    fm0.A++;
                    ks3 ks3Var = ic9.V0;
                    i15 i15Var = new i15(ic9Var, b2);
                    ic9Var.S = i15Var;
                    ks3Var.postRunnable(i15Var);
                    break;
                }
                break;
            case 5:
                if (ic9Var.S != null) {
                    fm0.d();
                    ic9Var.S = null;
                }
                ic9Var.z0 = false;
                ic9Var.l();
                Runnable runnable = ic9Var.C0;
                if (runnable != null) {
                    runnable.run();
                    ic9Var.C0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = ic9Var.e();
                    if (i == 1) {
                        if (ic9Var.W != null) {
                            createBitmap = ic9Var.W;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(ic9Var.b, ic9Var.c, ic9Var.K ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            ic9Var.W = createBitmap;
                            z = false;
                        }
                        int x = ic9Var.x(createBitmap, z);
                        if (x == 1) {
                            ic9Var.V = createBitmap;
                            ic9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    ic9Var.I0 = 0;
                    nm.h3(ic9Var.y0);
                } else if (i == 2) {
                    nm.i3(ic9Var.x0, ic9Var.I0);
                    ic9Var.I0 = Math.min((Math.max(ic9Var.I0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    nm.h3(ic9Var.x0);
                }
                CountDownLatch countDownLatch = ic9Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                ic9Var.h();
                break;
            default:
                ic9Var.start();
                break;
        }
    }
}
