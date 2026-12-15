// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ahd implements g65, h65 {
    public final /* synthetic */ bhd a;

    public /* synthetic */ ahd(bhd bhdVar) {
        this.a = bhdVar;
    }

    @Override // g65
    public final void onConnected(Bundle bundle) {
        bhd bhdVar = this.a;
        l7f.h(bhdVar.I);
        jua juaVar = bhdVar.w;
        l7f.h(juaVar);
        juaVar.B(new zgd(bhdVar));
    }

    @Override // h65
    public final void onConnectionFailed(mv2 mv2Var) {
        bhd bhdVar = this.a;
        ReentrantLock reentrantLock = bhdVar.b;
        reentrantLock.lock();
        try {
            if (bhdVar.x && !mv2Var.b()) {
                bhdVar.e();
                bhdVar.b();
            } else {
                bhdVar.f(mv2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // g65
    public final void onConnectionSuspended(int i) {
    }
}
