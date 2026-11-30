// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class owc implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zwc b;

    public /* synthetic */ owc(zwc zwcVar, byte b) {
        this.a = b;
        this.b = zwcVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        zwc zwcVar = this.b;
        switch (b) {
            case 0:
                zwcVar.p0((String) obj);
                break;
            case 1:
                zwcVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                zwcVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                zwcVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
