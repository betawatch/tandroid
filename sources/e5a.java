// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e5a implements Runnable {
    public final /* synthetic */ c7e[] a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ qhe d;
    public final /* synthetic */ x50 e;
    public final /* synthetic */ Handler f;

    public e5a(c7e[] c7eVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, qhe qheVar, x50 x50Var, Handler handler) {
        this.a = c7eVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = qheVar;
        this.e = x50Var;
        this.f = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c7e[] c7eVarArr = this.a;
        if (c7eVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    c7eVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                c7e c7eVar = c7eVarArr[0];
                c7eVar.getClass();
                if (Looper.myLooper() != c7eVar.k) {
                    dld.b("Transformer is accessed on the wrong thread.");
                    return;
                }
                og3 og3Var = c7eVar.o;
                if ((og3Var != null ? og3Var.b(this.e) : 0) == 2) {
                    this.d.a(Float.valueOf(r2.a / 100.0f));
                }
                this.f.postDelayed(this, 250L);
            }
        }
    }
}
