// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class edf implements yi0 {
    public final WeakReference a;
    public final zp b;
    public final boolean c;

    public edf(jdf jdfVar, zp zpVar, boolean z) {
        this.a = new WeakReference(jdfVar);
        this.b = zpVar;
        this.c = z;
    }

    @Override // yi0
    public final void a(nx2 nx2Var) {
        jdf jdfVar = (jdf) this.a.get();
        if (jdfVar == null) {
            return;
        }
        ReentrantLock reentrantLock = jdfVar.b;
        g4h.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == jdfVar.a.o.h);
        reentrantLock.lock();
        try {
            if (jdfVar.k(0)) {
                if (!nx2Var.d()) {
                    jdfVar.e(nx2Var, this.b, this.c);
                }
                if (jdfVar.l()) {
                    jdfVar.c();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
