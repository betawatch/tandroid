// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mab implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tbb b;

    public /* synthetic */ mab(tbb tbbVar, byte b) {
        this.a = b;
        this.b = tbbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        tbb tbbVar = this.b;
        switch (b) {
            case 0:
                tbbVar.j0(tLObject);
                break;
            default:
                tbbVar.k0(tLObject);
                break;
        }
    }
}
