// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s3g implements w75, x75 {
    public final /* synthetic */ t3g a;

    public /* synthetic */ s3g(t3g t3gVar) {
        this.a = t3gVar;
    }

    @Override // w75
    public final void onConnected(Bundle bundle) {
        t3g t3gVar = this.a;
        dvh.h(t3gVar.L);
        nsa nsaVar = t3gVar.w;
        dvh.h(nsaVar);
        nsaVar.B(new r3g(t3gVar));
    }

    @Override // x75
    public final void onConnectionFailed(vu2 vu2Var) {
        t3g t3gVar = this.a;
        ReentrantLock reentrantLock = t3gVar.b;
        reentrantLock.lock();
        try {
            if (t3gVar.x && !vu2Var.b()) {
                t3gVar.f();
                t3gVar.a();
            } else {
                t3gVar.g(vu2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // w75
    public final void onConnectionSuspended(int i) {
    }
}
