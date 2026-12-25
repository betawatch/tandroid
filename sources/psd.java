// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class psd implements bj0 {
    public final WeakReference a;
    public final bq b;
    public final boolean c;

    public psd(usd usdVar, bq bqVar, boolean z) {
        this.a = new WeakReference(usdVar);
        this.b = bqVar;
        this.c = z;
    }

    @Override // bj0
    public final void a(tx2 tx2Var) {
        usd usdVar = (usd) this.a.get();
        if (usdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = usdVar.b;
        rjf.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == usdVar.a.o.h);
        reentrantLock.lock();
        try {
            if (usdVar.j(0)) {
                if (!tx2Var.d()) {
                    usdVar.f(tx2Var, this.b, this.c);
                }
                if (usdVar.k()) {
                    usdVar.a();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
