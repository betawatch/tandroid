// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
