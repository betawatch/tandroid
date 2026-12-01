// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rbd implements a35, b35 {
    public final /* synthetic */ sbd a;

    public /* synthetic */ rbd(sbd sbdVar) {
        this.a = sbdVar;
    }

    @Override // a35
    public final void onConnected(Bundle bundle) {
        sbd sbdVar = this.a;
        w1f.h(sbdVar.I);
        xpa xpaVar = sbdVar.w;
        w1f.h(xpaVar);
        xpaVar.B(new qbd(sbdVar));
    }

    @Override // b35
    public final void onConnectionFailed(zt2 zt2Var) {
        sbd sbdVar = this.a;
        ReentrantLock reentrantLock = sbdVar.b;
        reentrantLock.lock();
        try {
            if (sbdVar.x && !zt2Var.b()) {
                sbdVar.f();
                sbdVar.b();
            } else {
                sbdVar.g(zt2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // a35
    public final void onConnectionSuspended(int i) {
    }
}
