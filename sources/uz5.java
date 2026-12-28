// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vz5 b;

    public /* synthetic */ uz5(vz5 vz5Var, byte b) {
        this.a = b;
        this.b = vz5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vz5 vz5Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new oz5(vz5Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                nm.h3(new va5(vz5Var, tL_error, (byte) 24));
                break;
        }
    }
}
