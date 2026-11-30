// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d3b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k4b b;

    public /* synthetic */ d3b(k4b k4bVar, byte b) {
        this.a = b;
        this.b = k4bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        k4b k4bVar = this.b;
        switch (b) {
            case 0:
                k4bVar.g0(tLObject);
                break;
            default:
                k4bVar.h0(tLObject);
                break;
        }
    }
}
