// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class opa implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ ppa b;

    public opa(ppa ppaVar, Runnable runnable) {
        this.b = ppaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new zc9(this, tLObject, this.a, (byte) 27));
    }
}
