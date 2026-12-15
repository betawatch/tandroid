// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d6b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a7b b;

    public /* synthetic */ d6b(a7b a7bVar, byte b) {
        this.a = b;
        this.b = a7bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        a7b a7bVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new g5b(a7bVar, tLObject, (byte) 1));
                break;
            case 1:
                bm.f3(new g5b(a7bVar, tLObject, (byte) 2));
                break;
            case 2:
                bm.f3(new g5b(a7bVar, tLObject, (byte) 3));
                break;
            case 3:
                bm.f3(new g5b(a7bVar, tLObject, (byte) 4));
                break;
            default:
                bm.f3(new g5b(a7bVar, tLObject, (byte) 0));
                break;
        }
    }
}
