// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nbd implements qg0 {
    public final WeakReference a;
    public final yn b;
    public final boolean c;

    public nbd(sbd sbdVar, yn ynVar, boolean z) {
        this.a = new WeakReference(sbdVar);
        this.b = ynVar;
        this.c = z;
    }

    @Override // qg0
    public final void a(zt2 zt2Var) {
        sbd sbdVar = (sbd) this.a.get();
        if (sbdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = sbdVar.b;
        w1f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == sbdVar.a.o.h);
        reentrantLock.lock();
        try {
            if (sbdVar.i(0)) {
                if (!zt2Var.c()) {
                    sbdVar.e(zt2Var, this.b, this.c);
                }
                if (sbdVar.j()) {
                    sbdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
