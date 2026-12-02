// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
