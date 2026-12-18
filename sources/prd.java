// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class prd implements wa5, xa5 {
    public final /* synthetic */ qrd a;

    public /* synthetic */ prd(qrd qrdVar) {
        this.a = qrdVar;
    }

    @Override // wa5
    public final void onConnected(Bundle bundle) {
        qrd qrdVar = this.a;
        mif.h(qrdVar.L);
        f2b f2bVar = qrdVar.w;
        mif.h(f2bVar);
        f2bVar.B(new ord(qrdVar));
    }

    @Override // xa5
    public final void onConnectionFailed(sw2 sw2Var) {
        qrd qrdVar = this.a;
        ReentrantLock reentrantLock = qrdVar.b;
        reentrantLock.lock();
        try {
            if (qrdVar.x && !sw2Var.b()) {
                qrdVar.g();
                qrdVar.c();
            } else {
                qrdVar.h(sw2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // wa5
    public final void onConnectionSuspended(int i) {
    }
}
