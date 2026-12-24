// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd9 b;

    public /* synthetic */ m05(cd9 cd9Var, byte b) {
        this.a = b;
        this.b = cd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        cd9 cd9Var = this.b;
        switch (b) {
            case 0:
                cd9Var.D(false);
                break;
            case 1:
                cd9Var.getClass();
                try {
                    nl0 nl0Var = cd9Var.A0;
                    if (nl0Var != null) {
                        nl0Var.c();
                    }
                } catch (Throwable unused) {
                }
                bm.g3(cd9Var.y0);
                break;
            case 2:
                cd9Var.Q = null;
                cd9Var.l();
                break;
            case 3:
                cd9Var.Y = true;
                if ((!cd9Var.j0 && cd9Var.X) || (cd9Var.R == null && cd9Var.S != null)) {
                    cd9Var.t();
                }
                cd9Var.l();
                break;
            case 4:
                if (!cd9Var.k0 && !cd9Var.W && cd9Var.f() && cd9Var.P == null) {
                    cd9Var.w0 = true;
                    if (cd9.S0 == null) {
                        cd9.k();
                    }
                    nl0.A++;
                    xr3 xr3Var = cd9.S0;
                    m05 m05Var = new m05(cd9Var, b2);
                    cd9Var.P = m05Var;
                    xr3Var.postRunnable(m05Var);
                    break;
                }
                break;
            case 5:
                if (cd9Var.P != null) {
                    nl0.d();
                    cd9Var.P = null;
                }
                cd9Var.w0 = false;
                cd9Var.l();
                Runnable runnable = cd9Var.z0;
                if (runnable != null) {
                    runnable.run();
                    cd9Var.z0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = cd9Var.e();
                    if (i == 1) {
                        if (cd9Var.T != null) {
                            createBitmap = cd9Var.T;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(cd9Var.b, cd9Var.c, cd9Var.H ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            cd9Var.T = createBitmap;
                            z = false;
                        }
                        int x = cd9Var.x(createBitmap, z);
                        if (x == 1) {
                            cd9Var.S = createBitmap;
                            cd9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    cd9Var.F0 = 0;
                    bm.g3(cd9Var.v0);
                } else if (i == 2) {
                    bm.h3(cd9Var.u0, cd9Var.F0);
                    cd9Var.F0 = Math.min((Math.max(cd9Var.F0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    bm.g3(cd9Var.u0);
                }
                CountDownLatch countDownLatch = cd9Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                cd9Var.h();
                break;
            default:
                cd9Var.start();
                break;
        }
    }
}
