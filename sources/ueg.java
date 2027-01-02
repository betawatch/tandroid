// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ueg implements yh0 {
    public final WeakReference a;
    public final op b;
    public final boolean c;

    public ueg(zeg zegVar, op opVar, boolean z) {
        this.a = new WeakReference(zegVar);
        this.b = opVar;
        this.c = z;
    }

    @Override // yh0
    public final void a(ks2 ks2Var) {
        zeg zegVar = (zeg) this.a.get();
        if (zegVar == null) {
            return;
        }
        ReentrantLock reentrantLock = zegVar.b;
        c7i.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == zegVar.a.o.h);
        reentrantLock.lock();
        try {
            if (zegVar.j(0)) {
                if (!ks2Var.d()) {
                    zegVar.f(ks2Var, this.b, this.c);
                }
                if (zegVar.k()) {
                    zegVar.c();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
