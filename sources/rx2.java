// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class rx2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jhe b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TLRPC.TL_error d;

    public /* synthetic */ rx2(jhe jheVar, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = jheVar;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.d;
        TLObject tLObject = this.c;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                jheVar.a(tLObject, tL_error);
                break;
            case 1:
                jheVar.a(tLObject instanceof TLRPC.TL_payments_starsRevenueStats ? ((TLRPC.TL_payments_starsRevenueStats) tLObject).status : null, tL_error);
                break;
            case 2:
                jheVar.a(tLObject instanceof TL_fragment.TL_collectibleInfo ? (TL_fragment.TL_collectibleInfo) tLObject : null, tL_error);
                break;
            default:
                jheVar.a(tLObject, tL_error);
                break;
        }
    }
}
