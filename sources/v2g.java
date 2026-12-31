// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class v2g implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3g b;

    public /* synthetic */ v2g(e3g e3gVar, byte b) {
        this.a = b;
        this.b = e3gVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        e3g e3gVar = this.b;
        switch (b) {
            case 0:
                e3gVar.y0((String) obj);
                break;
            case 1:
                e3gVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                e3gVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                e3gVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
