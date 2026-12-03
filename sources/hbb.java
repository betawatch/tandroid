// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
