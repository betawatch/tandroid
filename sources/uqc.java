// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uqc extends ImageReceiver {
    public final /* synthetic */ vqc J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uqc(vqc vqcVar) {
        super(null);
        this.J1 = vqcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, ym
    public final void invalidate() {
        this.J1.invalidate();
    }
}
