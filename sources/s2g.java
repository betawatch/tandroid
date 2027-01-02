// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class s2g implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b3g b;

    public /* synthetic */ s2g(b3g b3gVar, byte b) {
        this.a = b;
        this.b = b3gVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        b3g b3gVar = this.b;
        switch (b) {
            case 0:
                b3gVar.z0((String) obj);
                break;
            case 1:
                b3gVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                b3gVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                b3gVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
