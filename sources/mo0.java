// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wo0 b;

    public /* synthetic */ mo0(wo0 wo0Var, byte b) {
        this.a = b;
        this.b = wo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        wo0 wo0Var = this.b;
        switch (b) {
            case 0:
                wo0Var.h0 = false;
                wo0Var.J0(true);
                break;
            case 1:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                wo0Var.F0(countDownLatch, null);
                wo0Var.G0(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                or7.f(wo0Var.T).d(new mo0(wo0Var, (byte) 4));
                break;
            case 2:
                wo0Var.h0 = false;
                wo0Var.J0(true);
                break;
            case 3:
                wo0Var.h0 = false;
                wo0Var.J0(true);
                break;
            default:
                gl.d3(new mo0(wo0Var, b2));
                break;
        }
    }
}
