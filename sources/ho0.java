// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfc b;
    public final /* synthetic */ rfc c;

    public /* synthetic */ ho0(rfc rfcVar, rfc rfcVar2, byte b) {
        this.a = b;
        this.b = rfcVar;
        this.c = rfcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                hm.c3(new bu6(tL_error, this.b, this.c));
                break;
            default:
                hm.c3(new rb7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
