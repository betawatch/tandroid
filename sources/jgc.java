// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jgc extends ImageReceiver {
    public final /* synthetic */ kgc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgc(kgc kgcVar) {
        super(null);
        this.K1 = kgcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, en
    public final void invalidate() {
        this.K1.invalidate();
    }
}
