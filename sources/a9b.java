// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a9b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hab b;

    public /* synthetic */ a9b(hab habVar, byte b) {
        this.a = b;
        this.b = habVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hab habVar = this.b;
        switch (b) {
            case 0:
                habVar.i0(tLObject);
                break;
            default:
                habVar.j0(tLObject);
                break;
        }
    }
}
