// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u48 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a68 b;

    public /* synthetic */ u48(a68 a68Var, byte b) {
        this.a = b;
        this.b = a68Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        a68 a68Var = this.b;
        switch (b) {
            case 0:
                a68Var.getClass();
                ol.d3(new th7(a68Var, tL_error, tLObject, (byte) 22));
                break;
            case 1:
                a68Var.getClass();
                ol.d3(new rp7(a68Var, tL_error, (byte) 27));
                break;
            case 2:
                a68Var.getClass();
                ol.d3(new q48(a68Var, (byte) 5));
                break;
            default:
                ol.d3(new rp7(a68Var, tLObject, (byte) 26));
                break;
        }
    }
}
