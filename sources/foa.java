// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class foa implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ goa b;

    public foa(goa goaVar, Runnable runnable) {
        this.b = goaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cm.f3(new es9(this, tLObject, this.a, (byte) 22));
    }
}
