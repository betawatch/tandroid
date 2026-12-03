// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mcd implements eh0 {
    public final WeakReference a;
    public final no b;
    public final boolean c;

    public mcd(rcd rcdVar, no noVar, boolean z) {
        this.a = new WeakReference(rcdVar);
        this.b = noVar;
        this.c = z;
    }

    @Override // eh0
    public final void a(su2 su2Var) {
        rcd rcdVar = (rcd) this.a.get();
        if (rcdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = rcdVar.b;
        u2f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == rcdVar.a.o.h);
        reentrantLock.lock();
        try {
            if (rcdVar.i(0)) {
                if (!su2Var.c()) {
                    rcdVar.e(su2Var, this.b, this.c);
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
