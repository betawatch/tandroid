// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei1 b;

    public /* synthetic */ bi1(ei1 ei1Var, byte b) {
        this.a = b;
        this.b = ei1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ei1 ei1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                ei1Var.a(countDownLatch, null);
                ei1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                bm.f3(new bi1(ei1Var, (byte) 3));
                break;
            case 1:
                ei1Var.H = false;
                ei1Var.d(true);
                break;
            case 2:
                ei1Var.H = false;
                ei1Var.d(true);
                break;
            default:
                ei1Var.H = false;
                ei1Var.d(true);
                break;
        }
    }
}
