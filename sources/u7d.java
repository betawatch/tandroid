// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u7d implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e8d b;

    public /* synthetic */ u7d(e8d e8dVar, byte b) {
        this.a = b;
        this.b = e8dVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        e8d e8dVar = this.b;
        switch (b) {
            case 0:
                e8dVar.s0((String) obj);
                break;
            case 1:
                e8dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                e8dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                e8dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
