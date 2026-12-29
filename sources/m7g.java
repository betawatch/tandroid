// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m7g implements x75, y75 {
    public final /* synthetic */ n7g a;

    public /* synthetic */ m7g(n7g n7gVar) {
        this.a = n7gVar;
    }

    @Override // x75
    public final void onConnected(Bundle bundle) {
        n7g n7gVar = this.a;
        ryh.h(n7gVar.L);
        gua guaVar = n7gVar.w;
        ryh.h(guaVar);
        guaVar.B(new l7g(n7gVar));
    }

    @Override // y75
    public final void onConnectionFailed(wu2 wu2Var) {
        n7g n7gVar = this.a;
        ReentrantLock reentrantLock = n7gVar.b;
        reentrantLock.lock();
        try {
            if (n7gVar.x && !wu2Var.b()) {
                n7gVar.f();
                n7gVar.a();
            } else {
                n7gVar.g(wu2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // x75
    public final void onConnectionSuspended(int i) {
    }
}
