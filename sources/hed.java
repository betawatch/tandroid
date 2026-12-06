// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hed implements ih0 {
    public final WeakReference a;
    public final so b;
    public final boolean c;

    public hed(med medVar, so soVar, boolean z) {
        this.a = new WeakReference(medVar);
        this.b = soVar;
        this.c = z;
    }

    @Override // ih0
    public final void a(wu2 wu2Var) {
        med medVar = (med) this.a.get();
        if (medVar == null) {
            return;
        }
        ReentrantLock reentrantLock = medVar.b;
        r4f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == medVar.a.o.h);
        reentrantLock.lock();
        try {
            if (medVar.j(0)) {
                if (!wu2Var.c()) {
                    medVar.e(wu2Var, this.b, this.c);
                }
                if (medVar.k()) {
                    medVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
