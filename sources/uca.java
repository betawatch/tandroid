// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class uca implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ vca b;

    public uca(vca vcaVar, Runnable runnable) {
        this.b = vcaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new hs9((Object) this, (Object) tLObject, (Object) this.a, (byte) 15));
    }
}
