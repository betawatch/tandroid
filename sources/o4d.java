// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o4d implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x4d b;

    public /* synthetic */ o4d(x4d x4dVar, byte b) {
        this.a = b;
        this.b = x4dVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        x4d x4dVar = this.b;
        switch (b) {
            case 0:
                x4dVar.s0((String) obj);
                break;
            case 1:
                x4dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                x4dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                x4dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
