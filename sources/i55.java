// default package

import android.graphics.Bitmap;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj9 b;

    public /* synthetic */ i55(qj9 qj9Var, byte b) {
        this.a = b;
        this.b = qj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Bitmap createBitmap;
        boolean z;
        byte b = this.a;
        byte b2 = 1;
        qj9 qj9Var = this.b;
        switch (b) {
            case 0:
                qj9Var.D(false);
                break;
            case 1:
                qj9Var.getClass();
                try {
                    bn0 bn0Var = qj9Var.D0;
                    if (bn0Var != null) {
                        bn0Var.c();
                    }
                } catch (Throwable unused) {
                }
                an.h3(qj9Var.B0);
                break;
            case 2:
                qj9Var.T = null;
                qj9Var.l();
                break;
            case 3:
                qj9Var.b0 = true;
                if ((!qj9Var.m0 && qj9Var.a0) || (qj9Var.U == null && qj9Var.V != null)) {
                    qj9Var.t();
                }
                qj9Var.l();
                break;
            case 4:
                if (!qj9Var.n0 && !qj9Var.Z && qj9Var.f() && qj9Var.S == null) {
                    qj9Var.z0 = true;
                    if (qj9.V0 == null) {
                        qj9.k();
                    }
                    bn0.A++;
                    kv3 kv3Var = qj9.V0;
                    i55 i55Var = new i55(qj9Var, b2);
                    qj9Var.S = i55Var;
                    kv3Var.postRunnable(i55Var);
                    break;
                }
                break;
            case 5:
                if (qj9Var.S != null) {
                    bn0.d();
                    qj9Var.S = null;
                }
                qj9Var.z0 = false;
                qj9Var.l();
                Runnable runnable = qj9Var.C0;
                if (runnable != null) {
                    runnable.run();
                    qj9Var.C0 = null;
                    break;
                }
                break;
            case 6:
                try {
                    i = qj9Var.e();
                    if (i == 1) {
                        if (qj9Var.W != null) {
                            createBitmap = qj9Var.W;
                            z = true;
                        } else {
                            createBitmap = Bitmap.createBitmap(qj9Var.b, qj9Var.c, qj9Var.K ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                            qj9Var.W = createBitmap;
                            z = false;
                        }
                        int x = qj9Var.x(createBitmap, z);
                        if (x == 1) {
                            qj9Var.V = createBitmap;
                            qj9Var.d();
                        }
                        i = x;
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                    i = 2;
                }
                if (i == 1) {
                    qj9Var.I0 = 0;
                    an.h3(qj9Var.y0);
                } else if (i == 2) {
                    an.i3(qj9Var.x0, qj9Var.I0);
                    qj9Var.I0 = Math.min((Math.max(qj9Var.I0, 2) * 3) / 2, 2000);
                } else if (i == 3) {
                    an.h3(qj9Var.x0);
                }
                CountDownLatch countDownLatch = qj9Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    break;
                }
                break;
            case 7:
                qj9Var.h();
                break;
            default:
                qj9Var.start();
                break;
        }
    }
}
