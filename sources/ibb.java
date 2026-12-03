// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class ibb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ xbb c;

    public ibb(xbb xbbVar, long j, qic qicVar) {
        this.c = xbbVar;
        this.a = j;
        this.b = qicVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new j69((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
