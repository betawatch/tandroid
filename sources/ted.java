// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ted implements ph0 {
    public final WeakReference a;
    public final zo b;
    public final boolean c;

    public ted(yed yedVar, zo zoVar, boolean z) {
        this.a = new WeakReference(yedVar);
        this.b = zoVar;
        this.c = z;
    }

    @Override // ph0
    public final void a(av2 av2Var) {
        yed yedVar = (yed) this.a.get();
        if (yedVar == null) {
            return;
        }
        ReentrantLock reentrantLock = yedVar.b;
        f5f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == yedVar.a.o.h);
        reentrantLock.lock();
        try {
            if (yedVar.i(0)) {
                if (!av2Var.c()) {
                    yedVar.e(av2Var, this.b, this.c);
                }
                if (yedVar.j()) {
                    yedVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
