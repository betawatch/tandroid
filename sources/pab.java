// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class pab implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ ebb c;

    public pab(ebb ebbVar, long j, vhc vhcVar) {
        this.c = ebbVar;
        this.a = j;
        this.b = vhcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new r59((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
