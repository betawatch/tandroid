// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class oad implements b25, c25 {
    public final /* synthetic */ pad a;

    public /* synthetic */ oad(pad padVar) {
        this.a = padVar;
    }

    @Override // b25
    public final void onConnected(Bundle bundle) {
        pad padVar = this.a;
        r0f.h(padVar.I);
        qoa qoaVar = padVar.w;
        r0f.h(qoaVar);
        qoaVar.B(new nad(padVar));
    }

    @Override // c25
    public final void onConnectionFailed(gt2 gt2Var) {
        pad padVar = this.a;
        ReentrantLock reentrantLock = padVar.b;
        reentrantLock.lock();
        try {
            if (padVar.x && !gt2Var.b()) {
                padVar.f();
                padVar.b();
            } else {
                padVar.g(gt2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // b25
    public final void onConnectionSuspended(int i) {
    }
}
