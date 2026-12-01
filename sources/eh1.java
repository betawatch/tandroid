// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh1 b;

    public /* synthetic */ eh1(hh1 hh1Var, byte b) {
        this.a = b;
        this.b = hh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh1 hh1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                hh1Var.a(countDownLatch, null);
                hh1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                gl.d3(new eh1(hh1Var, (byte) 3));
                break;
            case 1:
                hh1Var.H = false;
                hh1Var.d(true);
                break;
            case 2:
                hh1Var.H = false;
                hh1Var.d(true);
                break;
            default:
                hh1Var.H = false;
                hh1Var.d(true);
                break;
        }
    }
}
