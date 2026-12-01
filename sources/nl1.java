// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r69 b;

    public /* synthetic */ nl1(r69 r69Var, byte b) {
        this.a = b;
        this.b = r69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        r69 r69Var = this.b;
        switch (b) {
            case 0:
                r69Var.C(false);
                break;
            case 1:
                r69Var.getClass();
                try {
                    pk0 pk0Var = r69Var.C0;
                    if (pk0Var != null) {
                        pk0Var.b();
                    }
                } catch (Throwable unused) {
                }
                gl.d3(r69Var.A0);
                break;
            case 2:
                r69Var.Q = null;
                r69Var.k();
                break;
            case 3:
                r69Var.Y = true;
                if ((!r69Var.l0 && r69Var.X) || (r69Var.R == null && r69Var.S != null)) {
                    r69Var.s();
                }
                r69Var.k();
                break;
            case 4:
                if (!r69Var.m0 && !r69Var.W && r69Var.f() && r69Var.P == null) {
                    r69Var.y0 = true;
                    if (r69.U0 == null) {
                        r69.U0 = new bq3("cache generator queue", true);
                    }
                    pk0.A++;
                    bq3 bq3Var = r69.U0;
                    nl1 nl1Var = new nl1(r69Var, b2);
                    r69Var.P = nl1Var;
                    bq3Var.postRunnable(nl1Var);
                    break;
                }
                break;
            case 5:
                if (r69Var.P != null) {
                    pk0.c();
                    r69Var.P = null;
                }
                r69Var.y0 = false;
                r69Var.k();
                Runnable runnable = r69Var.B0;
                if (runnable != null) {
                    runnable.run();
                    r69Var.B0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = r69Var.e();
                    if (i == 1) {
                        if (r69Var.T != null) {
                            createBitmap = r69Var.T;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(r69Var.b, r69Var.c, r69Var.H ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            r69Var.T = createBitmap;
                            z = false;
                        }
                        int w = r69Var.w(createBitmap, z);
                        if (w == 1) {
                            r69Var.S = createBitmap;
                            r69Var.d();
                        }
                        i = w;
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    r69Var.H0 = 0;
                    gl.d3(r69Var.x0);
                } else if (i == 2) {
                    gl.e3(r69Var.w0, r69Var.H0);
                    r69Var.H0 = Math.min((Math.max(r69Var.H0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    gl.d3(r69Var.w0);
                }
                CountDownLatch countDownLatch = r69Var.V;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                r69Var.h();
                break;
            default:
                r69Var.start();
                break;
        }
    }
}
