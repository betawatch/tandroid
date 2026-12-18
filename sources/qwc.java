// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qwc extends ImageReceiver {
    public final /* synthetic */ rwc Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qwc(rwc rwcVar) {
        super(null);
        this.Q1 = rwcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, zm
    public final void invalidate() {
        this.Q1.invalidate();
    }
}
