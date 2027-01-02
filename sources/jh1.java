// default package

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh1 b;

    public /* synthetic */ jh1(mh1 mh1Var, byte b) {
        this.a = b;
        this.b = mh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mh1 mh1Var = this.b;
        switch (b) {
            case 0:
                CountDownLatch countDownLatch = new CountDownLatch(2);
                mh1Var.a(countDownLatch, null);
                mh1Var.b(countDownLatch, null);
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                }
                pm.h3(new jh1(mh1Var, (byte) 3));
                break;
            case 1:
                mh1Var.K = false;
                mh1Var.d(true);
                break;
            case 2:
                mh1Var.K = false;
                mh1Var.d(true);
                break;
            default:
                mh1Var.K = false;
                mh1Var.d(true);
                break;
        }
    }
}
