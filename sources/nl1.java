// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t69 b;

    public /* synthetic */ nl1(t69 t69Var, byte b) {
        this.a = b;
        this.b = t69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        t69 t69Var = this.b;
        switch (b) {
            case 0:
                t69Var.C(false);
                break;
            case 1:
                t69Var.getClass();
                try {
                    pk0 pk0Var = t69Var.C0;
                    if (pk0Var != null) {
                        pk0Var.b();
                    }
                } catch (Throwable unused) {
                }
                gl.d3(t69Var.A0);
                break;
            case 2:
                t69Var.Q = null;
                t69Var.k();
                break;
            case 3:
                t69Var.Y = true;
                if ((!t69Var.l0 && t69Var.X) || (t69Var.R == null && t69Var.S != null)) {
                    t69Var.s();
                }
                t69Var.k();
                break;
            case 4:
                if (!t69Var.m0 && !t69Var.W && t69Var.f() && t69Var.P == null) {
                    t69Var.y0 = true;
                    if (t69.U0 == null) {
                        t69.U0 = new aq3("cache generator queue", true);
                    }
                    pk0.A++;
                    aq3 aq3Var = t69.U0;
                    nl1 nl1Var = new nl1(t69Var, b2);
                    t69Var.P = nl1Var;
                    aq3Var.postRunnable(nl1Var);
                    break;
                }
                break;
            case 5:
                if (t69Var.P != null) {
                    pk0.c();
                    t69Var.P = null;
                }
                t69Var.y0 = false;
                t69Var.k();
                Runnable runnable = t69Var.B0;
                if (runnable != null) {
                    runnable.run();
                    t69Var.B0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = t69Var.e();
                    if (i == 1) {
                        if (t69Var.T != null) {
                            createBitmap = t69Var.T;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(t69Var.b, t69Var.c, t69Var.H ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            t69Var.T = createBitmap;
                            z = false;
                        }
                        int w = t69Var.w(createBitmap, z);
                        if (w == 1) {
                            t69Var.S = createBitmap;
                            t69Var.d();
                        }
                        i = w;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    t69Var.H0 = 0;
                    gl.d3(t69Var.x0);
                } else if (i == 2) {
                    gl.e3(t69Var.w0, t69Var.H0);
                    t69Var.H0 = Math.min((Math.max(t69Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    gl.d3(t69Var.w0);
                }
                CountDownLatch countDownLatch = t69Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                t69Var.h();
                break;
            default:
                t69Var.start();
                break;
        }
    }
}
