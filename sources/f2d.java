// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class f2d implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p2d b;

    public /* synthetic */ f2d(p2d p2dVar, byte b) {
        this.a = b;
        this.b = p2dVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        p2d p2dVar = this.b;
        switch (b) {
            case 0:
                p2dVar.s0((String) obj);
                break;
            case 1:
                p2dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                p2dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                p2dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
