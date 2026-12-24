// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class mkd implements q65, r65 {
    public final /* synthetic */ nkd a;

    public /* synthetic */ mkd(nkd nkdVar) {
        this.a = nkdVar;
    }

    @Override // q65
    public final void onConnected(Bundle bundle) {
        nkd nkdVar = this.a;
        saf.h(nkdVar.I);
        cwa cwaVar = nkdVar.w;
        saf.h(cwaVar);
        cwaVar.B(new lkd(nkdVar));
    }

    @Override // r65
    public final void onConnectionFailed(kv2 kv2Var) {
        nkd nkdVar = this.a;
        ReentrantLock reentrantLock = nkdVar.b;
        reentrantLock.lock();
        try {
            if (nkdVar.x && !kv2Var.b()) {
                nkdVar.g();
                nkdVar.c();
            } else {
                nkdVar.h(kv2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // q65
    public final void onConnectionSuspended(int i) {
    }
}
