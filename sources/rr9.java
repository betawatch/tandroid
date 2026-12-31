// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rr9 implements Runnable {
    public final /* synthetic */ r9f[] a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ yjf d;
    public final /* synthetic */ d50 e;
    public final /* synthetic */ Handler f;

    public rr9(r9f[] r9fVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, yjf yjfVar, d50 d50Var, Handler handler) {
        this.a = r9fVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = yjfVar;
        this.e = d50Var;
        this.f = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r9f[] r9fVarArr = this.a;
        if (r9fVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    r9fVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                r9f r9fVar = r9fVarArr[0];
                r9fVar.getClass();
                if (Looper.myLooper() != r9fVar.k) {
                    une.b("Transformer is accessed on the wrong thread.");
                    return;
                }
                dc3 dc3Var = r9fVar.o;
                if ((dc3Var != null ? dc3Var.b(this.e) : 0) == 2) {
                    this.d.a(Float.valueOf(r2.a / 100.0f));
                }
                this.f.postDelayed(this, 250L);
            }
        }
    }
}
