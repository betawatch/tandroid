// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oab implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vbb b;

    public /* synthetic */ oab(vbb vbbVar, byte b) {
        this.a = b;
        this.b = vbbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vbb vbbVar = this.b;
        switch (b) {
            case 0:
                vbbVar.j0(tLObject);
                break;
            default:
                vbbVar.k0(tLObject);
                break;
        }
    }
}
