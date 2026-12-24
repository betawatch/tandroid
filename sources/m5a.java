// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class m5a implements Runnable {
    public final /* synthetic */ ync[] a;
    public final /* synthetic */ CountDownLatch b;
    public final /* synthetic */ AtomicBoolean c;
    public final /* synthetic */ kyc d;
    public final /* synthetic */ z50 e;
    public final /* synthetic */ Handler f;

    public m5a(ync[] yncVarArr, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, kyc kycVar, z50 z50Var, Handler handler) {
        this.a = yncVarArr;
        this.b = countDownLatch;
        this.c = atomicBoolean;
        this.d = kycVar;
        this.e = z50Var;
        this.f = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ync[] yncVarArr = this.a;
        if (yncVarArr[0] != null) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch.getCount() != 0) {
                if (this.c.get()) {
                    yncVarArr[0].b();
                    countDownLatch.countDown();
                    return;
                }
                ync yncVar = yncVarArr[0];
                yncVar.getClass();
                if (Looper.myLooper() != yncVar.k) {
                    w5c.h("Transformer is accessed on the wrong thread.");
                    return;
                }
                wg3 wg3Var = yncVar.o;
                if ((wg3Var != null ? wg3Var.b(this.e) : 0) == 2) {
                    this.d.a(Float.valueOf(r2.a / 100.0f));
                }
                this.f.postDelayed(this, 250L);
            }
        }
    }
}
