// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qx9 implements Runnable {
    public final /* synthetic */ h1f[] a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ ubf d;
    public final /* synthetic */ i50 e;
    public final /* synthetic */ Handler f;

    public qx9(h1f[] h1fVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, ubf ubfVar, i50 i50Var, Handler handler) {
        this.a = h1fVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = ubfVar;
        this.e = i50Var;
        this.f = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h1f[] h1fVarArr = this.a;
        if (h1fVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    h1fVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                h1f h1fVar = h1fVarArr[0];
                h1fVar.getClass();
                if (Looper.myLooper() != h1fVar.k) {
                    rfe.b("Transformer is accessed on the wrong thread.");
                    return;
                }
                sd3 sd3Var = h1fVar.o;
                if ((sd3Var != null ? sd3Var.b(this.e) : 0) == 2) {
                    this.d.a(Float.valueOf(r2.a / 100.0f));
                }
                this.f.postDelayed(this, 250L);
            }
        }
    }
}
