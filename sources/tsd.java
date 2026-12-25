// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class tsd implements bc5, cc5 {
    public final /* synthetic */ usd a;

    public /* synthetic */ tsd(usd usdVar) {
        this.a = usdVar;
    }

    @Override // bc5
    public final void onConnected(Bundle bundle) {
        usd usdVar = this.a;
        rjf.h(usdVar.L);
        t2b t2bVar = usdVar.w;
        rjf.h(t2bVar);
        t2bVar.B(new ssd(usdVar));
    }

    @Override // cc5
    public final void onConnectionFailed(tx2 tx2Var) {
        usd usdVar = this.a;
        ReentrantLock reentrantLock = usdVar.b;
        reentrantLock.lock();
        try {
            if (usdVar.x && !tx2Var.b()) {
                usdVar.g();
                usdVar.a();
            } else {
                usdVar.h(tx2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // bc5
    public final void onConnectionSuspended(int i) {
    }
}
