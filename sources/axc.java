// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class axc implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jxc b;

    public /* synthetic */ axc(jxc jxcVar, byte b) {
        this.a = b;
        this.b = jxcVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        jxc jxcVar = this.b;
        switch (b) {
            case 0:
                jxcVar.r0((String) obj);
                break;
            case 1:
                jxcVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                jxcVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                jxcVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
