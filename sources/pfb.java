// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pfb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ cnc b;
    public final /* synthetic */ egb c;

    public pfb(egb egbVar, long j, cnc cncVar) {
        this.c = egbVar;
        this.a = j;
        this.b = cncVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new ea9((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
