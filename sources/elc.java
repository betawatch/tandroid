// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class elc extends ImageReceiver {
    public final /* synthetic */ flc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elc(flc flcVar) {
        super(null);
        this.K1 = flcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, rm
    public final void invalidate() {
        this.K1.invalidate();
    }
}
