// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ikd implements ph0 {
    public final WeakReference a;
    public final ap b;
    public final boolean c;

    public ikd(nkd nkdVar, ap apVar, boolean z) {
        this.a = new WeakReference(nkdVar);
        this.b = apVar;
        this.c = z;
    }

    @Override // ph0
    public final void a(kv2 kv2Var) {
        nkd nkdVar = (nkd) this.a.get();
        if (nkdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = nkdVar.b;
        raf.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == nkdVar.a.o.h);
        reentrantLock.lock();
        try {
            if (nkdVar.k(0)) {
                if (!kv2Var.d()) {
                    nkdVar.f(kv2Var, this.b, this.c);
                }
                if (nkdVar.l()) {
                    nkdVar.c();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
