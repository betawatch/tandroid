// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mcf extends ImageReceiver {
    public final /* synthetic */ ncf Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mcf(ncf ncfVar) {
        super(null);
        this.Q1 = ncfVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, kn
    public final void invalidate() {
        this.Q1.invalidate();
    }
}
