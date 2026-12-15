// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pnc extends ImageReceiver {
    public final /* synthetic */ qnc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pnc(qnc qncVar) {
        super(null);
        this.K1 = qncVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, ym
    public final void invalidate() {
        this.K1.invalidate();
    }
}
