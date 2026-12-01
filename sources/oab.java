// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class oab implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ shc b;
    public final /* synthetic */ dbb c;

    public oab(dbb dbbVar, long j, shc shcVar) {
        this.c = dbbVar;
        this.a = j;
        this.b = shcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new p59((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
