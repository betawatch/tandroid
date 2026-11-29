// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j3b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q4b b;

    public /* synthetic */ j3b(q4b q4bVar, byte b) {
        this.a = b;
        this.b = q4bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        q4b q4bVar = this.b;
        switch (b) {
            case 0:
                q4bVar.i0(tLObject);
                break;
            default:
                q4bVar.j0(tLObject);
                break;
        }
    }
}
