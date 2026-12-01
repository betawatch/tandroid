// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class nab implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ z26 b;
    public final /* synthetic */ dbb c;

    public nab(dbb dbbVar, long j, z26 z26Var) {
        this.c = dbbVar;
        this.a = j;
        this.b = z26Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new p59(this, tLObject, this.a, this.b, (byte) 11));
    }
}
