// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jga implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ kga b;

    public jga(kga kgaVar, Runnable runnable) {
        this.b = kgaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new fq9((Object) this, (Object) tLObject, (Object) this.a, (byte) 19));
    }
}
