// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kn9 implements Runnable {
    public final /* synthetic */ s9f[] a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ xjf d;
    public final /* synthetic */ c50 e;
    public final /* synthetic */ Handler f;

    public kn9(s9f[] s9fVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, xjf xjfVar, c50 c50Var, Handler handler) {
        this.a = s9fVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = xjfVar;
        this.e = c50Var;
        this.f = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s9f[] s9fVarArr = this.a;
        if (s9fVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    s9fVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                s9f s9fVar = s9fVarArr[0];
                s9fVar.getClass();
                if (Looper.myLooper() != s9fVar.k) {
                    fce.b("Transformer is accessed on the wrong thread.");
                    return;
                }
                za3 za3Var = s9fVar.o;
                if ((za3Var != null ? za3Var.b(this.e) : 0) == 2) {
                    this.d.a(Float.valueOf(r2.a / 100.0f));
                }
                this.f.postDelayed(this, 250L);
            }
        }
    }
}
