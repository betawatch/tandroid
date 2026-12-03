// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pic b;
    public final /* synthetic */ pic c;

    public /* synthetic */ eo0(pic picVar, pic picVar2, byte b) {
        this.a = b;
        this.b = picVar;
        this.c = picVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ol.d3(new zv6(tL_error, this.b, this.c));
                break;
            default:
                ol.d3(new qd7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
