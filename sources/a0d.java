// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a0d implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k0d b;

    public /* synthetic */ a0d(k0d k0dVar, byte b) {
        this.a = b;
        this.b = k0dVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        k0d k0dVar = this.b;
        switch (b) {
            case 0:
                k0dVar.r0((String) obj);
                break;
            case 1:
                k0dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                k0dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                k0dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
