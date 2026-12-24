// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ey2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dyc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TLRPC.TL_error d;

    public /* synthetic */ ey2(dyc dycVar, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = dycVar;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.d;
        TLObject tLObject = this.c;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                dycVar.a(tLObject, tL_error);
                break;
            case 1:
                dycVar.a(tLObject instanceof TLRPC.TL_payments_starsRevenueStats ? ((TLRPC.TL_payments_starsRevenueStats) tLObject).status : null, tL_error);
                break;
            case 2:
                dycVar.a(tLObject instanceof TL_fragment.TL_collectibleInfo ? (TL_fragment.TL_collectibleInfo) tLObject : null, tL_error);
                break;
            default:
                dycVar.a(tLObject, tL_error);
                break;
        }
    }
}
