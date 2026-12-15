// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pgd implements d65, e65 {
    public final /* synthetic */ qgd a;

    public /* synthetic */ pgd(qgd qgdVar) {
        this.a = qgdVar;
    }

    @Override // d65
    public final void onConnected(Bundle bundle) {
        qgd qgdVar = this.a;
        z6f.h(qgdVar.I);
        fua fuaVar = qgdVar.w;
        z6f.h(fuaVar);
        fuaVar.B(new ogd(qgdVar));
    }

    @Override // e65
    public final void onConnectionFailed(mv2 mv2Var) {
        qgd qgdVar = this.a;
        ReentrantLock reentrantLock = qgdVar.b;
        reentrantLock.lock();
        try {
            if (qgdVar.x && !mv2Var.b()) {
                qgdVar.e();
                qgdVar.b();
            } else {
                qgdVar.f(mv2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // d65
    public final void onConnectionSuspended(int i) {
    }
}
