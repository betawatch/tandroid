// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fga implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ gga b;

    public fga(gga ggaVar, Runnable runnable) {
        this.b = ggaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new aq9((Object) this, (Object) tLObject, (Object) this.a, (byte) 19));
    }
}
