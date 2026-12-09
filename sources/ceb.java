// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ceb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ glc b;
    public final /* synthetic */ reb c;

    public ceb(reb rebVar, long j, glc glcVar) {
        this.c = rebVar;
        this.a = j;
        this.b = glcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new g99((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
