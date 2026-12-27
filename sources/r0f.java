// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r0f implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1f b;

    public /* synthetic */ r0f(c1f c1fVar, byte b) {
        this.a = b;
        this.b = c1fVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        c1f c1fVar = this.b;
        switch (b) {
            case 0:
                c1fVar.z0((String) obj);
                break;
            case 1:
                c1fVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                c1fVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                c1fVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
