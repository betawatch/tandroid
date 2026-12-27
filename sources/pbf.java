// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pbf implements yi0 {
    public final WeakReference a;
    public final zp b;
    public final boolean c;

    public pbf(ubf ubfVar, zp zpVar, boolean z) {
        this.a = new WeakReference(ubfVar);
        this.b = zpVar;
        this.c = z;
    }

    @Override // yi0
    public final void a(mx2 mx2Var) {
        ubf ubfVar = (ubf) this.a.get();
        if (ubfVar == null) {
            return;
        }
        ReentrantLock reentrantLock = ubfVar.b;
        t2h.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == ubfVar.a.o.h);
        reentrantLock.lock();
        try {
            if (ubfVar.k(0)) {
                if (!mx2Var.d()) {
                    ubfVar.e(mx2Var, this.b, this.c);
                }
                if (ubfVar.l()) {
                    ubfVar.c();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
