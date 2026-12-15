// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mfb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ xmc b;
    public final /* synthetic */ bgb c;

    public mfb(bgb bgbVar, long j, xmc xmcVar) {
        this.c = bgbVar;
        this.a = j;
        this.b = xmcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new ba9((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
