// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class iga implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ jga b;

    public iga(jga jgaVar, Runnable runnable) {
        this.b = jgaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new eq9((Object) this, (Object) tLObject, (Object) this.a, (byte) 19));
    }
}
