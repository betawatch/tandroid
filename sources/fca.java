// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fca implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ gca b;

    public fca(gca gcaVar, Runnable runnable) {
        this.b = gcaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new os9((Object) this, (Object) tLObject, (Object) this.a, (byte) 14));
    }
}
