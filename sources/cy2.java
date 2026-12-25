// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class cy2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vwc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TLRPC.TL_error d;

    public /* synthetic */ cy2(vwc vwcVar, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = vwcVar;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.d;
        TLObject tLObject = this.c;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                vwcVar.a(tLObject, tL_error);
                break;
            case 1:
                vwcVar.a(tLObject instanceof TLRPC.TL_payments_starsRevenueStats ? ((TLRPC.TL_payments_starsRevenueStats) tLObject).status : null, tL_error);
                break;
            case 2:
                vwcVar.a(tLObject instanceof TL_fragment.TL_collectibleInfo ? (TL_fragment.TL_collectibleInfo) tLObject : null, tL_error);
                break;
            default:
                vwcVar.a(tLObject, tL_error);
                break;
        }
    }
}
