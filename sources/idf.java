// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class idf implements yb5, zb5 {
    public final /* synthetic */ jdf a;

    public /* synthetic */ idf(jdf jdfVar) {
        this.a = jdfVar;
    }

    @Override // yb5
    public final void onConnected(Bundle bundle) {
        jdf jdfVar = this.a;
        g4h.h(jdfVar.L);
        l3b l3bVar = jdfVar.w;
        g4h.h(l3bVar);
        l3bVar.B(new hdf(jdfVar));
    }

    @Override // zb5
    public final void onConnectionFailed(nx2 nx2Var) {
        jdf jdfVar = this.a;
        ReentrantLock reentrantLock = jdfVar.b;
        reentrantLock.lock();
        try {
            if (jdfVar.x && !nx2Var.b()) {
                jdfVar.g();
                jdfVar.c();
            } else {
                jdfVar.h(nx2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // yb5
    public final void onConnectionSuspended(int i) {
    }
}
