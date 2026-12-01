// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cca implements RequestDelegate {
    public final /* synthetic */ String a;
    public final /* synthetic */ eca b;

    public cca(eca ecaVar, String str) {
        this.b = ecaVar;
        this.a = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new bca((Object) this, (Object) this.a, (byte) 0));
    }
}
