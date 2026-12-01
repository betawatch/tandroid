// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
