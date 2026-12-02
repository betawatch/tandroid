// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class gca implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ hca b;

    public gca(hca hcaVar, Runnable runnable) {
        this.b = hcaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new sr9((Object) this, (Object) tLObject, (Object) this.a, (byte) 15));
    }
}
