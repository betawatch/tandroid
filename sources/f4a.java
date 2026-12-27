// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f4a implements Runnable {
    public final /* synthetic */ q5e[] a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ ege d;
    public final /* synthetic */ x50 e;
    public final /* synthetic */ Handler f;

    public f4a(q5e[] q5eVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, ege egeVar, x50 x50Var, Handler handler) {
        this.a = q5eVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = egeVar;
        this.e = x50Var;
        this.f = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q5e[] q5eVarArr = this.a;
        if (q5eVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    q5eVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                q5e q5eVar = q5eVarArr[0];
                q5eVar.getClass();
                if (Looper.myLooper() != q5eVar.k) {
                    ujd.b("Transformer is accessed on the wrong thread.");
                    return;
                }
                ng3 ng3Var = q5eVar.o;
                if ((ng3Var != null ? ng3Var.b(this.e) : 0) == 2) {
                    this.d.a(Float.valueOf(r2.a / 100.0f));
                }
                this.f.postDelayed(this, 250L);
            }
        }
    }
}
