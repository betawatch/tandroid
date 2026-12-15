// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi1 b;

    public /* synthetic */ ci1(fi1 fi1Var, byte b) {
        this.a = b;
        this.b = fi1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fi1 fi1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                fi1Var.a(countDownLatch, null);
                fi1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                bm.f3(new ci1(fi1Var, (byte) 3));
                break;
            case 1:
                fi1Var.H = false;
                fi1Var.d(true);
                break;
            case 2:
                fi1Var.H = false;
                fi1Var.d(true);
                break;
            default:
                fi1Var.H = false;
                fi1Var.d(true);
                break;
        }
    }
}
