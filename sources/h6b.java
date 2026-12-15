// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h6b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7b b;

    public /* synthetic */ h6b(e7b e7bVar, byte b) {
        this.a = b;
        this.b = e7bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        e7b e7bVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new k5b(e7bVar, tLObject, (byte) 1));
                break;
            case 1:
                bm.f3(new k5b(e7bVar, tLObject, (byte) 2));
                break;
            case 2:
                bm.f3(new k5b(e7bVar, tLObject, (byte) 3));
                break;
            case 3:
                bm.f3(new k5b(e7bVar, tLObject, (byte) 4));
                break;
            default:
                bm.f3(new k5b(e7bVar, tLObject, (byte) 0));
                break;
        }
    }
}
