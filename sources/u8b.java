// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u8b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z9b b;

    public /* synthetic */ u8b(z9b z9bVar, byte b) {
        this.a = b;
        this.b = z9bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        z9b z9bVar = this.b;
        switch (b) {
            case 0:
                z9bVar.q0(tLObject);
                break;
            default:
                z9bVar.r0(tLObject);
                break;
        }
    }
}
