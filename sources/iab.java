// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iab implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pbb b;

    public /* synthetic */ iab(pbb pbbVar, byte b) {
        this.a = b;
        this.b = pbbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pbb pbbVar = this.b;
        switch (b) {
            case 0:
                pbbVar.j0(tLObject);
                break;
            default:
                pbbVar.k0(tLObject);
                break;
        }
    }
}
