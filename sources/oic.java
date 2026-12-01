// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
