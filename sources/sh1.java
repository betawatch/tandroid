// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh1 b;

    public /* synthetic */ sh1(vh1 vh1Var, byte b) {
        this.a = b;
        this.b = vh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vh1 vh1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                vh1Var.a(countDownLatch, null);
                vh1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                pl.e3(new sh1(vh1Var, (byte) 3));
                break;
            case 1:
                vh1Var.H = false;
                vh1Var.d(true);
                break;
            case 2:
                vh1Var.H = false;
                vh1Var.d(true);
                break;
            default:
                vh1Var.H = false;
                vh1Var.d(true);
                break;
        }
    }
}
