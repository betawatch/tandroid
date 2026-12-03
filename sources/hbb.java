// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class hbb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ pic b;
    public final /* synthetic */ wbb c;

    public hbb(wbb wbbVar, long j, pic picVar) {
        this.c = wbbVar;
        this.a = j;
        this.b = picVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new i69((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
