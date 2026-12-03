// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rca implements RequestDelegate {
    public final /* synthetic */ String a;
    public final /* synthetic */ tca b;

    public rca(tca tcaVar, String str) {
        this.b = tcaVar;
        this.a = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new jca((Object) this, (Object) this.a, (byte) 1));
    }
}
