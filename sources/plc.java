// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class plc extends ImageReceiver {
    public final /* synthetic */ qlc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public plc(qlc qlcVar) {
        super(null);
        this.K1 = qlcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, xm
    public final void invalidate() {
        this.K1.invalidate();
    }
}
