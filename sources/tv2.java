// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class tv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vpc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TLRPC.TL_error d;

    public /* synthetic */ tv2(vpc vpcVar, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = vpcVar;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.d;
        TLObject tLObject = this.c;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                vpcVar.a(tLObject, tL_error);
                break;
            case 1:
                vpcVar.a(tLObject instanceof TLRPC.TL_payments_starsRevenueStats ? ((TLRPC.TL_payments_starsRevenueStats) tLObject).status : null, tL_error);
                break;
            case 2:
                vpcVar.a(tLObject instanceof TL_fragment.TL_collectibleInfo ? (TL_fragment.TL_collectibleInfo) tLObject : null, tL_error);
                break;
            default:
                vpcVar.a(tLObject, tL_error);
                break;
        }
    }
}
