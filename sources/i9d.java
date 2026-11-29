// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class i9d implements c25, d25 {
    public final /* synthetic */ j9d a;

    public /* synthetic */ i9d(j9d j9dVar) {
        this.a = j9dVar;
    }

    @Override // c25
    public final void onConnected(Bundle bundle) {
        j9d j9dVar = this.a;
        hze.h(j9dVar.I);
        sna snaVar = j9dVar.w;
        hze.h(snaVar);
        snaVar.B(new h9d(j9dVar));
    }

    @Override // d25
    public final void onConnectionFailed(cu2 cu2Var) {
        j9d j9dVar = this.a;
        ReentrantLock reentrantLock = j9dVar.b;
        reentrantLock.lock();
        try {
            if (j9dVar.x && !cu2Var.b()) {
                j9dVar.f();
                j9dVar.b();
            } else {
                j9dVar.g(cu2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // c25
    public final void onConnectionSuspended(int i) {
    }
}
