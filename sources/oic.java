// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
