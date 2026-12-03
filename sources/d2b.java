// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b3b b;

    public /* synthetic */ d2b(b3b b3bVar, byte b) {
        this.a = b;
        this.b = b3bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        b3b b3bVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new g1b(b3bVar, tLObject, (byte) 1));
                break;
            case 1:
                ol.d3(new g1b(b3bVar, tLObject, (byte) 2));
                break;
            case 2:
                ol.d3(new g1b(b3bVar, tLObject, (byte) 3));
                break;
            case 3:
                ol.d3(new g1b(b3bVar, tLObject, (byte) 4));
                break;
            default:
                ol.d3(new g1b(b3bVar, tLObject, (byte) 0));
                break;
        }
    }
}
