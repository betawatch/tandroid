// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ijc extends ImageReceiver {
    public final /* synthetic */ jjc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ijc(jjc jjcVar) {
        super(null);
        this.K1 = jjcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, mm
    public final void invalidate() {
        this.K1.invalidate();
    }
}
