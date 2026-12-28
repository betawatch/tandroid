// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mdb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ r66 b;
    public final /* synthetic */ deb c;

    public mdb(deb debVar, long j, r66 r66Var) {
        this.c = debVar;
        this.a = j;
        this.b = r66Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new o99(this, tLObject, this.a, this.b, (byte) 11));
    }
}
