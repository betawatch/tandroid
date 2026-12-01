// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dca implements RequestDelegate {
    public final /* synthetic */ String a;
    public final /* synthetic */ fca b;

    public dca(fca fcaVar, String str) {
        this.b = fcaVar;
        this.a = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new vba((Object) this, (Object) this.a, (byte) 1));
    }
}
