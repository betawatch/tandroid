// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o1d implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x1d b;

    public /* synthetic */ o1d(x1d x1dVar, byte b) {
        this.a = b;
        this.b = x1dVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        x1d x1dVar = this.b;
        switch (b) {
            case 0:
                x1dVar.r0((String) obj);
                break;
            case 1:
                x1dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                x1dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                x1dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
