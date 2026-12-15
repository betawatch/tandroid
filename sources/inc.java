// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class inc extends ImageReceiver {
    public final /* synthetic */ jnc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public inc(jnc jncVar) {
        super(null);
        this.K1 = jncVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, ym
    public final void invalidate() {
        this.K1.invalidate();
    }
}
