// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ndb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ d8f b;
    public final /* synthetic */ deb c;

    public ndb(deb debVar, long j, d8f d8fVar) {
        this.c = debVar;
        this.a = j;
        this.b = d8fVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new o99((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
