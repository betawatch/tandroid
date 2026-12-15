// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jfb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ qmc b;
    public final /* synthetic */ yfb c;

    public jfb(yfb yfbVar, long j, qmc qmcVar) {
        this.c = yfbVar;
        this.a = j;
        this.b = qmcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new y99((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
