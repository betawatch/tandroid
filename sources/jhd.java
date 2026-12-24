// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jhd implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thd b;

    public /* synthetic */ jhd(thd thdVar, byte b) {
        this.a = b;
        this.b = thdVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        thd thdVar = this.b;
        switch (b) {
            case 0:
                thdVar.z0((String) obj);
                break;
            case 1:
                thdVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                thdVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                thdVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
