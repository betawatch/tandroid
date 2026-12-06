// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class v1d implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e2d b;

    public /* synthetic */ v1d(e2d e2dVar, byte b) {
        this.a = b;
        this.b = e2dVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        e2d e2dVar = this.b;
        switch (b) {
            case 0:
                e2dVar.r0((String) obj);
                break;
            case 1:
                e2dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                e2dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                e2dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
