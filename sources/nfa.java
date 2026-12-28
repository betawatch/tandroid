// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nfa implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ ofa b;

    public nfa(ofa ofaVar, Runnable runnable) {
        this.b = ofaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new d89(this, tLObject, this.a, (byte) 26));
    }
}
