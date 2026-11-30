// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfc b;
    public final /* synthetic */ gfc c;

    public /* synthetic */ hn0(gfc gfcVar, gfc gfcVar2, byte b) {
        this.a = b;
        this.b = gfcVar;
        this.c = gfcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gl.d3(new ht6(tL_error, this.b, this.c));
                break;
            default:
                gl.d3(new va7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
