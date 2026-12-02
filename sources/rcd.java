// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class rcd implements u35, v35 {
    public final /* synthetic */ scd a;

    public /* synthetic */ rcd(scd scdVar) {
        this.a = scdVar;
    }

    @Override // u35
    public final void onConnected(Bundle bundle) {
        scd scdVar = this.a;
        v2f.h(scdVar.I);
        oqa oqaVar = scdVar.w;
        v2f.h(oqaVar);
        oqaVar.B(new qcd(scdVar));
    }

    @Override // v35
    public final void onConnectionFailed(ru2 ru2Var) {
        scd scdVar = this.a;
        ReentrantLock reentrantLock = scdVar.b;
        reentrantLock.lock();
        try {
            if (scdVar.x && !ru2Var.b()) {
                scdVar.f();
                scdVar.b();
            } else {
                scdVar.g(ru2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // u35
    public final void onConnectionSuspended(int i) {
    }
}
