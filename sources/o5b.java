// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o5b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w6b b;

    public /* synthetic */ o5b(w6b w6bVar, byte b) {
        this.a = b;
        this.b = w6bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        w6b w6bVar = this.b;
        switch (b) {
            case 0:
                w6bVar.i0(tLObject);
                break;
            default:
                w6bVar.j0(tLObject);
                break;
        }
    }
}
