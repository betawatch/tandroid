// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
