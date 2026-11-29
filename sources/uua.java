// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uua implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ sxa b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ uua(sxa sxaVar, long j, long j2, rfc rfcVar, long j3) {
        this.b = sxaVar;
        this.c = j;
        this.d = j2;
        this.f = rfcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                sxa sxaVar = this.b;
                sxaVar.getClass();
                hm.c3(new bva(sxaVar, (ie) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                hm.c3(new bva(this.b, tLObject, this.c, this.d, (rfc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ uua(sxa sxaVar, ie ieVar, long j, long j2, long j3) {
        this.b = sxaVar;
        this.f = ieVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
