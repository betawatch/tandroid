// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e9d implements gh0 {
    public final WeakReference a;
    public final ap b;
    public final boolean c;

    public e9d(j9d j9dVar, ap apVar, boolean z) {
        this.a = new WeakReference(j9dVar);
        this.b = apVar;
        this.c = z;
    }

    @Override // gh0
    public final void a(cu2 cu2Var) {
        j9d j9dVar = (j9d) this.a.get();
        if (j9dVar == null) {
            return;
        }
        ReentrantLock reentrantLock = j9dVar.b;
        hze.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == j9dVar.a.o.h);
        reentrantLock.lock();
        try {
            if (j9dVar.i(0)) {
                if (!cu2Var.c()) {
                    j9dVar.e(cu2Var, this.b, this.c);
                }
                if (j9dVar.j()) {
                    j9dVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
