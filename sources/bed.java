// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bed implements eh0 {
    public final WeakReference a;
    public final no b;
    public final boolean c;

    public bed(ged gedVar, no noVar, boolean z) {
        this.a = new WeakReference(gedVar);
        this.b = noVar;
        this.c = z;
    }

    @Override // eh0
    public final void a(su2 su2Var) {
        ged gedVar = (ged) this.a.get();
        if (gedVar == null) {
            return;
        }
        ReentrantLock reentrantLock = gedVar.b;
        n4f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == gedVar.a.o.h);
        reentrantLock.lock();
        try {
            if (gedVar.i(0)) {
                if (!su2Var.c()) {
                    gedVar.e(su2Var, this.b, this.c);
                }
                if (gedVar.j()) {
                    gedVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
