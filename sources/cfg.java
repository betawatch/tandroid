// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cfg implements c55, d55 {
    public final /* synthetic */ dfg a;

    public /* synthetic */ cfg(dfg dfgVar) {
        this.a = dfgVar;
    }

    @Override // c55
    public final void onConnected(Bundle bundle) {
        dfg dfgVar = this.a;
        z6i.h(dfgVar.L);
        pna pnaVar = dfgVar.w;
        z6i.h(pnaVar);
        pnaVar.B(new bfg(dfgVar));
    }

    @Override // d55
    public final void onConnectionFailed(gt2 gt2Var) {
        dfg dfgVar = this.a;
        ReentrantLock reentrantLock = dfgVar.b;
        reentrantLock.lock();
        try {
            if (dfgVar.x && !gt2Var.b()) {
                dfgVar.f();
                dfgVar.a();
            } else {
                dfgVar.g(gt2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // c55
    public final void onConnectionSuspended(int i) {
    }
}
