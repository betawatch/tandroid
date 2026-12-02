// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ncd implements dh0 {
    public final WeakReference a;
    public final mo b;
    public final boolean c;

    public ncd(scd scdVar, mo moVar, boolean z) {
        this.a = new WeakReference(scdVar);
        this.b = moVar;
        this.c = z;
    }

    @Override // dh0
    public final void a(ru2 ru2Var) {
        scd scdVar = (scd) this.a.get();
        if (scdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = scdVar.b;
        v2f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == scdVar.a.o.h);
        reentrantLock.lock();
        try {
            if (scdVar.i(0)) {
                if (!ru2Var.c()) {
                    scdVar.e(ru2Var, this.b, this.c);
                }
                if (scdVar.j()) {
                    scdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
