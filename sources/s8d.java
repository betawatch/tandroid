// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class s8d implements fg0 {
    public final WeakReference a;
    public final yn b;
    public final boolean c;

    public s8d(x8d x8dVar, yn ynVar, boolean z) {
        this.a = new WeakReference(x8dVar);
        this.b = ynVar;
        this.c = z;
    }

    @Override // fg0
    public final void a(ft2 ft2Var) {
        x8d x8dVar = (x8d) this.a.get();
        if (x8dVar == null) {
            return;
        }
        ReentrantLock reentrantLock = x8dVar.b;
        vye.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == x8dVar.a.o.h);
        reentrantLock.lock();
        try {
            if (x8dVar.i(0)) {
                if (!ft2Var.c()) {
                    x8dVar.e(ft2Var, this.b, this.c);
                }
                if (x8dVar.j()) {
                    x8dVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
