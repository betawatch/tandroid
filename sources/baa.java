// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class baa implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ caa b;

    public baa(caa caaVar, Runnable runnable) {
        this.b = caaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hm.c3(new cu9((Object) this, (Object) tLObject, (Object) this.a, (byte) 9));
    }
}
