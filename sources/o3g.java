// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class o3g implements fi0 {
    public final WeakReference a;
    public final mp b;
    public final boolean c;

    public o3g(t3g t3gVar, mp mpVar, boolean z) {
        this.a = new WeakReference(t3gVar);
        this.b = mpVar;
        this.c = z;
    }

    @Override // fi0
    public final void a(vu2 vu2Var) {
        t3g t3gVar = (t3g) this.a.get();
        if (t3gVar == null) {
            return;
        }
        ReentrantLock reentrantLock = t3gVar.b;
        dvh.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == t3gVar.a.o.h);
        reentrantLock.lock();
        try {
            if (t3gVar.j(0)) {
                if (!vu2Var.d()) {
                    t3gVar.c(vu2Var, this.b, this.c);
                }
                if (t3gVar.k()) {
                    t3gVar.a();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
