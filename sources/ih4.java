// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi4 b;

    public /* synthetic */ ih4(gi4 gi4Var, byte b) {
        this.a = b;
        this.b = gi4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        gi4 gi4Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new c24(gi4Var, tLObject, (byte) 27));
                break;
            default:
                gi4Var.getClass();
                ol.d3(new dx2(gi4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
