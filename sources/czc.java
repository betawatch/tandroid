// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class czc extends ImageReceiver {
    public final /* synthetic */ dzc Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czc(dzc dzcVar) {
        super(null);
        this.Q1 = dzcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, zn
    public final void invalidate() {
        this.Q1.invalidate();
    }
}
