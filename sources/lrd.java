// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lrd implements bi0 {
    public final WeakReference a;
    public final bp b;
    public final boolean c;

    public lrd(qrd qrdVar, bp bpVar, boolean z) {
        this.a = new WeakReference(qrdVar);
        this.b = bpVar;
        this.c = z;
    }

    @Override // bi0
    public final void a(sw2 sw2Var) {
        qrd qrdVar = (qrd) this.a.get();
        if (qrdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = qrdVar.b;
        mif.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == qrdVar.a.o.h);
        reentrantLock.lock();
        try {
            if (qrdVar.j(0)) {
                if (!sw2Var.c()) {
                    qrdVar.f(sw2Var, this.b, this.c);
                }
                if (qrdVar.k()) {
                    qrdVar.c();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
