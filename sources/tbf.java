// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tbf implements xb5, yb5 {
    public final /* synthetic */ ubf a;

    public /* synthetic */ tbf(ubf ubfVar) {
        this.a = ubfVar;
    }

    @Override // xb5
    public final void onConnected(Bundle bundle) {
        ubf ubfVar = this.a;
        t2h.h(ubfVar.L);
        m2b m2bVar = ubfVar.w;
        t2h.h(m2bVar);
        m2bVar.B(new sbf(ubfVar));
    }

    @Override // yb5
    public final void onConnectionFailed(mx2 mx2Var) {
        ubf ubfVar = this.a;
        ReentrantLock reentrantLock = ubfVar.b;
        reentrantLock.lock();
        try {
            if (ubfVar.x && !mx2Var.b()) {
                ubfVar.g();
                ubfVar.c();
            } else {
                ubfVar.h(mx2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // xb5
    public final void onConnectionSuspended(int i) {
    }
}
