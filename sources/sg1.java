// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg1 b;

    public /* synthetic */ sg1(vg1 vg1Var, byte b) {
        this.a = b;
        this.b = vg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vg1 vg1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                vg1Var.a(countDownLatch, null);
                vg1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                hl.d3(new sg1(vg1Var, (byte) 3));
                break;
            case 1:
                vg1Var.H = false;
                vg1Var.d(true);
                break;
            case 2:
                vg1Var.H = false;
                vg1Var.d(true);
                break;
            default:
                vg1Var.H = false;
                vg1Var.d(true);
                break;
        }
    }
}
