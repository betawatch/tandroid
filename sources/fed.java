// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fed implements d45, e45 {
    public final /* synthetic */ ged a;

    public /* synthetic */ fed(ged gedVar) {
        this.a = gedVar;
    }

    @Override // d45
    public final void onConnected(Bundle bundle) {
        ged gedVar = this.a;
        n4f.h(gedVar.I);
        ura uraVar = gedVar.w;
        n4f.h(uraVar);
        uraVar.B(new eed(gedVar));
    }

    @Override // e45
    public final void onConnectionFailed(su2 su2Var) {
        ged gedVar = this.a;
        ReentrantLock reentrantLock = gedVar.b;
        reentrantLock.lock();
        try {
            if (gedVar.x && !su2Var.b()) {
                gedVar.f();
                gedVar.b();
            } else {
                gedVar.g(su2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // d45
    public final void onConnectionSuspended(int i) {
    }
}
