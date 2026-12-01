// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class obd implements qg0 {
    public final WeakReference a;
    public final yn b;
    public final boolean c;

    public obd(tbd tbdVar, yn ynVar, boolean z) {
        this.a = new WeakReference(tbdVar);
        this.b = ynVar;
        this.c = z;
    }

    @Override // qg0
    public final void a(zt2 zt2Var) {
        tbd tbdVar = (tbd) this.a.get();
        if (tbdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = tbdVar.b;
        x1f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == tbdVar.a.o.h);
        reentrantLock.lock();
        try {
            if (tbdVar.i(0)) {
                if (!zt2Var.c()) {
                    tbdVar.e(zt2Var, this.b, this.c);
                }
                if (tbdVar.j()) {
                    tbdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
