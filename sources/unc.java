// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class unc extends ImageReceiver {
    public final /* synthetic */ vnc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public unc(vnc vncVar) {
        super(null);
        this.K1 = vncVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, ym
    public final void invalidate() {
        this.K1.invalidate();
    }
}
