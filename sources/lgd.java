// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lgd implements ph0 {
    public final WeakReference a;
    public final ap b;
    public final boolean c;

    public lgd(qgd qgdVar, ap apVar, boolean z) {
        this.a = new WeakReference(qgdVar);
        this.b = apVar;
        this.c = z;
    }

    @Override // ph0
    public final void a(mv2 mv2Var) {
        qgd qgdVar = (qgd) this.a.get();
        if (qgdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = qgdVar.b;
        z6f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == qgdVar.a.o.h);
        reentrantLock.lock();
        try {
            if (qgdVar.i(0)) {
                if (!mv2Var.c()) {
                    qgdVar.d(mv2Var, this.b, this.c);
                }
                if (qgdVar.j()) {
                    qgdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
