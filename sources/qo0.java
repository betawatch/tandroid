// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cnc b;
    public final /* synthetic */ cnc c;

    public /* synthetic */ qo0(cnc cncVar, cnc cncVar2, byte b) {
        this.a = b;
        this.b = cncVar;
        this.c = cncVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new ly6(tL_error, this.b, this.c));
                break;
            default:
                bm.f3(new eg7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
