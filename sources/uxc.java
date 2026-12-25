// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uxc extends ImageReceiver {
    public final /* synthetic */ vxc Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uxc(vxc vxcVar) {
        super(null);
        this.Q1 = vxcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, zn
    public final void invalidate() {
        this.Q1.invalidate();
    }
}
