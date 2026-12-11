// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class afa implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ bfa b;

    public afa(bfa bfaVar, Runnable runnable) {
        this.b = bfaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am.f3(new ep9((Object) this, (Object) tLObject, (Object) this.a, (byte) 17));
    }
}
