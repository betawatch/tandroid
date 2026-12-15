// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ifb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ c86 b;
    public final /* synthetic */ yfb c;

    public ifb(yfb yfbVar, long j, c86 c86Var) {
        this.c = yfbVar;
        this.a = j;
        this.b = c86Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new y99(this, tLObject, this.a, this.b, (byte) 11));
    }
}
