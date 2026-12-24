// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
