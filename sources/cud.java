// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cud implements ec5, fc5 {
    public final /* synthetic */ dud a;

    public /* synthetic */ cud(dud dudVar) {
        this.a = dudVar;
    }

    @Override // ec5
    public final void onConnected(Bundle bundle) {
        dud dudVar = this.a;
        zkf.h(dudVar.L);
        t3b t3bVar = dudVar.w;
        zkf.h(t3bVar);
        t3bVar.B(new bud(dudVar));
    }

    @Override // fc5
    public final void onConnectionFailed(vx2 vx2Var) {
        dud dudVar = this.a;
        ReentrantLock reentrantLock = dudVar.b;
        reentrantLock.lock();
        try {
            if (dudVar.x && !vx2Var.b()) {
                dudVar.g();
                dudVar.a();
            } else {
                dudVar.h(vx2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ec5
    public final void onConnectionSuspended(int i) {
    }
}
