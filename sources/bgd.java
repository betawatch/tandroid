// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class bgd implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kgd b;

    public /* synthetic */ bgd(kgd kgdVar, byte b) {
        this.a = b;
        this.b = kgdVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        kgd kgdVar = this.b;
        switch (b) {
            case 0:
                kgdVar.z0((String) obj);
                break;
            case 1:
                kgdVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                kgdVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                kgdVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
