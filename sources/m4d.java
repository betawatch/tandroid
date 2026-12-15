// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m4d implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4d b;

    public /* synthetic */ m4d(v4d v4dVar, byte b) {
        this.a = b;
        this.b = v4dVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        v4d v4dVar = this.b;
        switch (b) {
            case 0:
                v4dVar.s0((String) obj);
                break;
            case 1:
                v4dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                v4dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                v4dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
