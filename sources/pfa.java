// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pfa implements RequestDelegate {
    public final /* synthetic */ t9e a;
    public final /* synthetic */ qfa b;

    public pfa(qfa qfaVar, t9e t9eVar) {
        this.b = qfaVar;
        this.a = t9eVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new xx8(this, tL_error, this.a, tLObject, (byte) 18));
    }
}
