// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g6b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d7b b;

    public /* synthetic */ g6b(d7b d7bVar, byte b) {
        this.a = b;
        this.b = d7bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        d7b d7bVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new j5b(d7bVar, tLObject, (byte) 1));
                break;
            case 1:
                bm.f3(new j5b(d7bVar, tLObject, (byte) 2));
                break;
            case 2:
                bm.f3(new j5b(d7bVar, tLObject, (byte) 3));
                break;
            case 3:
                bm.f3(new j5b(d7bVar, tLObject, (byte) 4));
                break;
            default:
                bm.f3(new j5b(d7bVar, tLObject, (byte) 0));
                break;
        }
    }
}
