// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
