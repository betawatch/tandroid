// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kad implements fg0 {
    public final WeakReference a;
    public final zn b;
    public final boolean c;

    public kad(pad padVar, zn znVar, boolean z) {
        this.a = new WeakReference(padVar);
        this.b = znVar;
        this.c = z;
    }

    @Override // fg0
    public final void a(gt2 gt2Var) {
        pad padVar = (pad) this.a.get();
        if (padVar == null) {
            return;
        }
        ReentrantLock reentrantLock = padVar.b;
        r0f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == padVar.a.o.h);
        reentrantLock.lock();
        try {
            if (padVar.i(0)) {
                if (!gt2Var.c()) {
                    padVar.e(gt2Var, this.b, this.c);
                }
                if (padVar.j()) {
                    padVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
