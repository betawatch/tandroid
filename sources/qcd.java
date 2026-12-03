// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
