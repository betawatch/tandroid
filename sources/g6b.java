// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g6b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o7b b;

    public /* synthetic */ g6b(o7b o7bVar, byte b) {
        this.a = b;
        this.b = o7bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o7b o7bVar = this.b;
        switch (b) {
            case 0:
                o7bVar.i0(tLObject);
                break;
            default:
                o7bVar.j0(tLObject);
                break;
        }
    }
}
