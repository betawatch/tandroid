// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class hbb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ t36 b;
    public final /* synthetic */ xbb c;

    public hbb(xbb xbbVar, long j, t36 t36Var) {
        this.c = xbbVar;
        this.a = j;
        this.b = t36Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new j69(this, tLObject, this.a, this.b, (byte) 11));
    }
}
