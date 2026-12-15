// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lga implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ mga b;

    public lga(mga mgaVar, Runnable runnable) {
        this.b = mgaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new hq9((Object) this, (Object) tLObject, (Object) this.a, (byte) 19));
    }
}
