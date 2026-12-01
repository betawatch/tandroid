// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n5b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v6b b;

    public /* synthetic */ n5b(v6b v6bVar, byte b) {
        this.a = b;
        this.b = v6bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        v6b v6bVar = this.b;
        switch (b) {
            case 0:
                v6bVar.h0(tLObject);
                break;
            default:
                v6bVar.i0(tLObject);
                break;
        }
    }
}
