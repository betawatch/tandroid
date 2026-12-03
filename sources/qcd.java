// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qcd implements v35, w35 {
    public final /* synthetic */ rcd a;

    public /* synthetic */ qcd(rcd rcdVar) {
        this.a = rcdVar;
    }

    @Override // v35
    public final void onConnected(Bundle bundle) {
        rcd rcdVar = this.a;
        u2f.h(rcdVar.I);
        oqa oqaVar = rcdVar.w;
        u2f.h(oqaVar);
        oqaVar.B(new pcd(rcdVar));
    }

    @Override // w35
    public final void onConnectionFailed(su2 su2Var) {
        rcd rcdVar = this.a;
        ReentrantLock reentrantLock = rcdVar.b;
        reentrantLock.lock();
        try {
            if (rcdVar.x && !su2Var.b()) {
                rcdVar.f();
                rcdVar.b();
            } else {
                rcdVar.g(su2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // v35
    public final void onConnectionSuspended(int i) {
    }
}
