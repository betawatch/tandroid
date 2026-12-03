// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class hbb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ u36 b;
    public final /* synthetic */ xbb c;

    public hbb(xbb xbbVar, long j, u36 u36Var) {
        this.c = xbbVar;
        this.a = j;
        this.b = u36Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new j69(this, tLObject, this.a, this.b, (byte) 11));
    }
}
