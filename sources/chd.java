// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class chd implements i65, j65 {
    public final /* synthetic */ dhd a;

    public /* synthetic */ chd(dhd dhdVar) {
        this.a = dhdVar;
    }

    @Override // i65
    public final void onConnected(Bundle bundle) {
        dhd dhdVar = this.a;
        n7f.h(dhdVar.I);
        lua luaVar = dhdVar.w;
        n7f.h(luaVar);
        luaVar.B(new bhd(dhdVar));
    }

    @Override // j65
    public final void onConnectionFailed(mv2 mv2Var) {
        dhd dhdVar = this.a;
        ReentrantLock reentrantLock = dhdVar.b;
        reentrantLock.lock();
        try {
            if (dhdVar.x && !mv2Var.b()) {
                dhdVar.e();
                dhdVar.b();
            } else {
                dhdVar.f(mv2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // i65
    public final void onConnectionSuspended(int i) {
    }
}
