// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j6b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g7b b;

    public /* synthetic */ j6b(g7b g7bVar, byte b) {
        this.a = b;
        this.b = g7bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        g7b g7bVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new m5b(g7bVar, tLObject, (byte) 1));
                break;
            case 1:
                bm.f3(new m5b(g7bVar, tLObject, (byte) 2));
                break;
            case 2:
                bm.f3(new m5b(g7bVar, tLObject, (byte) 3));
                break;
            case 3:
                bm.f3(new m5b(g7bVar, tLObject, (byte) 4));
                break;
            default:
                bm.f3(new m5b(g7bVar, tLObject, (byte) 0));
                break;
        }
    }
}
