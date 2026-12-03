// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua2 b;

    public /* synthetic */ na2(ua2 ua2Var, byte b) {
        this.a = b;
        this.b = ua2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ua2 ua2Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new po1(ua2Var, tL_error, tLObject));
                break;
            case 1:
                ol.d3(new pa2(ua2Var, (byte) 1));
                break;
            default:
                ua2Var.getClass();
                ol.d3(new pa2(ua2Var, (byte) 4));
                break;
        }
    }
}
