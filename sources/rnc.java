// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rnc extends ImageReceiver {
    public final /* synthetic */ snc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rnc(snc sncVar) {
        super(null);
        this.K1 = sncVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, ym
    public final void invalidate() {
        this.K1.invalidate();
    }
}
