// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfe b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TLRPC.TL_error d;

    public /* synthetic */ qx2(xfe xfeVar, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = xfeVar;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.d;
        TLObject tLObject = this.c;
        xfe xfeVar = this.b;
        switch (b) {
            case 0:
                xfeVar.a(tLObject, tL_error);
                break;
            case 1:
                xfeVar.a(tLObject instanceof TLRPC.TL_payments_starsRevenueStats ? ((TLRPC.TL_payments_starsRevenueStats) tLObject).status : null, tL_error);
                break;
            case 2:
                xfeVar.a(tLObject instanceof TL_fragment.TL_collectibleInfo ? (TL_fragment.TL_collectibleInfo) tLObject : null, tL_error);
                break;
            default:
                xfeVar.a(tLObject, tL_error);
                break;
        }
    }
}
