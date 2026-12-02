// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        ol.d3(new j69((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
