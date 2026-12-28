// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class lfa implements RequestDelegate {
    public final /* synthetic */ p3e a;
    public final /* synthetic */ mfa b;

    public lfa(mfa mfaVar, p3e p3eVar) {
        this.b = mfaVar;
        this.a = p3eVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new d89(this, tL_error, this.a, (byte) 25));
    }
}
