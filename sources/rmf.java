// default package

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class rmf extends AbstractOwnableSynchronizer implements Runnable {
    public final mbc a;

    public /* synthetic */ rmf(mbc mbcVar) {
        this.a = mbcVar;
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
