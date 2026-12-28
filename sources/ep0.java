// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8f b;
    public final /* synthetic */ d8f c;

    public /* synthetic */ ep0(d8f d8fVar, d8f d8fVar2, byte b) {
        this.a = b;
        this.b = d8fVar;
        this.c = d8fVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                nm.h3(new jy6(tL_error, this.b, this.c));
                break;
            default:
                nm.h3(new cf7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
