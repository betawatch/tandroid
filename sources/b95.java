// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class b95 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w7f b;

    public /* synthetic */ b95(w7f w7fVar, byte b) {
        this.a = b;
        this.b = w7fVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new yu2(w7fVar, tLObject, tL_error, (byte) 1));
                break;
            case 1:
                nm.h3(new yu2(w7fVar, tLObject, tL_error, (byte) 3));
                break;
            default:
                nm.h3(new yu2(w7fVar, tLObject, tL_error, (byte) 2));
                break;
        }
    }
}
