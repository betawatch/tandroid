// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xmc b;
    public final /* synthetic */ xmc c;

    public /* synthetic */ qo0(xmc xmcVar, xmc xmcVar2, byte b) {
        this.a = b;
        this.b = xmcVar;
        this.c = xmcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new iy6(tL_error, this.b, this.c));
                break;
            default:
                bm.f3(new bg7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
