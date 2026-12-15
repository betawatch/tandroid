// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ugd implements ph0 {
    public final WeakReference a;
    public final ap b;
    public final boolean c;

    public ugd(zgd zgdVar, ap apVar, boolean z) {
        this.a = new WeakReference(zgdVar);
        this.b = apVar;
        this.c = z;
    }

    @Override // ph0
    public final void a(mv2 mv2Var) {
        zgd zgdVar = (zgd) this.a.get();
        if (zgdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = zgdVar.b;
        j7f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == zgdVar.a.o.h);
        reentrantLock.lock();
        try {
            if (zgdVar.i(0)) {
                if (!mv2Var.c()) {
                    zgdVar.d(mv2Var, this.b, this.c);
                }
                if (zgdVar.j()) {
                    zgdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
