// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class oic extends ImageReceiver {
    public final /* synthetic */ pic K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oic(pic picVar) {
        super(null);
        this.K1 = picVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, dm
    public final void invalidate() {
        this.K1.invalidate();
    }
}
