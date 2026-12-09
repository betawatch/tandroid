// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class efd implements n55, o55 {
    public final /* synthetic */ ffd a;

    public /* synthetic */ efd(ffd ffdVar) {
        this.a = ffdVar;
    }

    @Override // n55
    public final void onConnected(Bundle bundle) {
        ffd ffdVar = this.a;
        o5f.h(ffdVar.I);
        dta dtaVar = ffdVar.w;
        o5f.h(dtaVar);
        dtaVar.B(new dfd(ffdVar));
    }

    @Override // o55
    public final void onConnectionFailed(bv2 bv2Var) {
        ffd ffdVar = this.a;
        ReentrantLock reentrantLock = ffdVar.b;
        reentrantLock.lock();
        try {
            if (ffdVar.x && !bv2Var.b()) {
                ffdVar.f();
                ffdVar.b();
            } else {
                ffdVar.g(bv2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // n55
    public final void onConnectionSuspended(int i) {
    }
}
