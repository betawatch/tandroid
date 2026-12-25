// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class l4a implements Runnable {
    public final /* synthetic */ qmc[] a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ cxc d;
    public final /* synthetic */ z50 e;
    public final /* synthetic */ Handler f;

    public l4a(qmc[] qmcVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, cxc cxcVar, z50 z50Var, Handler handler) {
        this.a = qmcVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = cxcVar;
        this.e = z50Var;
        this.f = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qmc[] qmcVarArr = this.a;
        if (qmcVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    qmcVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                qmc qmcVar = qmcVarArr[0];
                qmcVar.getClass();
                if (Looper.myLooper() != qmcVar.k) {
                    qac.g("Transformer is accessed on the wrong thread.");
                    return;
                }
                ug3 ug3Var = qmcVar.o;
                if ((ug3Var != null ? ug3Var.b(this.e) : 0) == 2) {
                    this.d.a(Float.valueOf(r2.a / 100.0f));
                }
                this.f.postDelayed(this, 250L);
            }
        }
    }
}
