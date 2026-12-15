// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a4d implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j4d b;

    public /* synthetic */ a4d(j4d j4dVar, byte b) {
        this.a = b;
        this.b = j4dVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        j4d j4dVar = this.b;
        switch (b) {
            case 0:
                j4dVar.s0((String) obj);
                break;
            case 1:
                j4dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                j4dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                j4dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
