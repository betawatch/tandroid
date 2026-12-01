// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dzc implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nzc b;

    public /* synthetic */ dzc(nzc nzcVar, byte b) {
        this.a = b;
        this.b = nzcVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        nzc nzcVar = this.b;
        switch (b) {
            case 0:
                nzcVar.q0((String) obj);
                break;
            case 1:
                nzcVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                nzcVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                nzcVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
