// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qcd implements t35, u35 {
    public final /* synthetic */ rcd a;

    public /* synthetic */ qcd(rcd rcdVar) {
        this.a = rcdVar;
    }

    @Override // t35
    public final void onConnected(Bundle bundle) {
        rcd rcdVar = this.a;
        u2f.h(rcdVar.I);
        nqa nqaVar = rcdVar.w;
        u2f.h(nqaVar);
        nqaVar.B(new pcd(rcdVar));
    }

    @Override // u35
    public final void onConnectionFailed(ru2 ru2Var) {
        rcd rcdVar = this.a;
        ReentrantLock reentrantLock = rcdVar.b;
        reentrantLock.lock();
        try {
            if (rcdVar.x && !ru2Var.b()) {
                rcdVar.f();
                rcdVar.b();
            } else {
                rcdVar.g(ru2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // t35
    public final void onConnectionSuspended(int i) {
    }
}
