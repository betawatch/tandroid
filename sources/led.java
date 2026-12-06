// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class led implements j45, k45 {
    public final /* synthetic */ med a;

    public /* synthetic */ led(med medVar) {
        this.a = medVar;
    }

    @Override // j45
    public final void onConnected(Bundle bundle) {
        med medVar = this.a;
        r4f.h(medVar.I);
        hsa hsaVar = medVar.w;
        r4f.h(hsaVar);
        hsaVar.B(new ked(medVar));
    }

    @Override // k45
    public final void onConnectionFailed(wu2 wu2Var) {
        med medVar = this.a;
        ReentrantLock reentrantLock = medVar.b;
        reentrantLock.lock();
        try {
            if (medVar.x && !wu2Var.b()) {
                medVar.f();
                medVar.b();
            } else {
                medVar.g(wu2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // j45
    public final void onConnectionSuspended(int i) {
    }
}
