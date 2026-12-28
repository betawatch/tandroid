// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uj1 b;

    public /* synthetic */ mj1(uj1 uj1Var, byte b) {
        this.a = b;
        this.b = uj1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        uj1 uj1Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new z11(uj1Var, tLObject, (byte) 29));
                break;
            case 1:
                if (emb.d(hqb.b, tLObject)) {
                    nm.h3(new lj1(uj1Var, (byte) 5));
                    break;
                }
                break;
            case 2:
                nm.h3(new z11(uj1Var, tL_error, (byte) 28));
                break;
            default:
                nm.h3(new fx0(uj1Var, tL_error, tLObject, (byte) 19));
                break;
        }
    }
}
