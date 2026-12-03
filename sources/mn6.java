// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bo6 b;

    public /* synthetic */ mn6(bo6 bo6Var, byte b) {
        this.a = b;
        this.b = bo6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        bo6 bo6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new w96(bo6Var, tL_error, (byte) 26));
                break;
            default:
                ol.d3(new ln6(bo6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
