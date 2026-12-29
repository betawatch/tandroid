// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i7g implements fi0 {
    public final WeakReference a;
    public final mp b;
    public final boolean c;

    public i7g(n7g n7gVar, mp mpVar, boolean z) {
        this.a = new WeakReference(n7gVar);
        this.b = mpVar;
        this.c = z;
    }

    @Override // fi0
    public final void a(wu2 wu2Var) {
        n7g n7gVar = (n7g) this.a.get();
        if (n7gVar == null) {
            return;
        }
        ReentrantLock reentrantLock = n7gVar.b;
        ryh.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == n7gVar.a.o.h);
        reentrantLock.lock();
        try {
            if (n7gVar.j(0)) {
                if (!wu2Var.d()) {
                    n7gVar.c(wu2Var, this.b, this.c);
                }
                if (n7gVar.k()) {
                    n7gVar.a();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
