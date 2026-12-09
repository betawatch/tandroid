// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p2d implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a3d b;

    public /* synthetic */ p2d(a3d a3dVar, byte b) {
        this.a = b;
        this.b = a3dVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        a3d a3dVar = this.b;
        switch (b) {
            case 0:
                a3dVar.r0((String) obj);
                break;
            case 1:
                a3dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                a3dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                a3dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
