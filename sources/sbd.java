// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class sbd implements z25, a35 {
    public final /* synthetic */ tbd a;

    public /* synthetic */ sbd(tbd tbdVar) {
        this.a = tbdVar;
    }

    @Override // z25
    public final void onConnected(Bundle bundle) {
        tbd tbdVar = this.a;
        x1f.h(tbdVar.I);
        ypa ypaVar = tbdVar.w;
        x1f.h(ypaVar);
        ypaVar.B(new rbd(tbdVar));
    }

    @Override // a35
    public final void onConnectionFailed(zt2 zt2Var) {
        tbd tbdVar = this.a;
        ReentrantLock reentrantLock = tbdVar.b;
        reentrantLock.lock();
        try {
            if (tbdVar.x && !zt2Var.b()) {
                tbdVar.f();
                tbdVar.b();
            } else {
                tbdVar.g(zt2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // z25
    public final void onConnectionSuspended(int i) {
    }
}
