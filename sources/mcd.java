// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mcd implements dh0 {
    public final WeakReference a;
    public final mo b;
    public final boolean c;

    public mcd(rcd rcdVar, mo moVar, boolean z) {
        this.a = new WeakReference(rcdVar);
        this.b = moVar;
        this.c = z;
    }

    @Override // dh0
    public final void a(ru2 ru2Var) {
        rcd rcdVar = (rcd) this.a.get();
        if (rcdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = rcdVar.b;
        u2f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == rcdVar.a.o.h);
        reentrantLock.lock();
        try {
            if (rcdVar.i(0)) {
                if (!ru2Var.c()) {
                    rcdVar.e(ru2Var, this.b, this.c);
                }
                if (rcdVar.j()) {
                    rcdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
