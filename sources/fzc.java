// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fzc implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pzc b;

    public /* synthetic */ fzc(pzc pzcVar, byte b) {
        this.a = b;
        this.b = pzcVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        pzc pzcVar = this.b;
        switch (b) {
            case 0:
                pzcVar.r0((String) obj);
                break;
            case 1:
                pzcVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                pzcVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                pzcVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
