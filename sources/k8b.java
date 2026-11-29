// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class k8b implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ rfc b;
    public final /* synthetic */ z8b c;

    public k8b(z8b z8bVar, long j, rfc rfcVar) {
        this.c = z8bVar;
        this.a = j;
        this.b = rfcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hm.c3(new o39((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
