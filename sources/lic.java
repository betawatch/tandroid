// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lic extends ImageReceiver {
    public final /* synthetic */ mic K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lic(mic micVar) {
        super(null);
        this.K1 = micVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, dm
    public final void invalidate() {
        this.K1.invalidate();
    }
}
