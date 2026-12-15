// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k4d implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4d b;

    public /* synthetic */ k4d(t4d t4dVar, byte b) {
        this.a = b;
        this.b = t4dVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        t4d t4dVar = this.b;
        switch (b) {
            case 0:
                t4dVar.s0((String) obj);
                break;
            case 1:
                t4dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                t4dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                t4dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
