// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class erf implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nrf b;

    public /* synthetic */ erf(nrf nrfVar, byte b) {
        this.a = b;
        this.b = nrfVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        nrf nrfVar = this.b;
        switch (b) {
            case 0:
                nrfVar.z0((String) obj);
                break;
            case 1:
                nrfVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                nrfVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                nrfVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
