// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dze implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nze b;

    public /* synthetic */ dze(nze nzeVar, byte b) {
        this.a = b;
        this.b = nzeVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        nze nzeVar = this.b;
        switch (b) {
            case 0:
                nzeVar.z0((String) obj);
                break;
            case 1:
                nzeVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                nzeVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                nzeVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
