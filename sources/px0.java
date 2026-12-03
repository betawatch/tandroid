// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class px0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx0 b;

    public /* synthetic */ px0(qx0 qx0Var, byte b) {
        this.a = b;
        this.b = qx0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qx0 qx0Var = this.b;
        switch (b) {
            case 0:
                vx0 vx0Var = qx0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    ah7.s1(vx0Var.I).Z3((TLRPC.TL_updates) tLObject, false);
                }
                pl.e3(new uw0(vx0Var, (byte) 16));
                break;
            default:
                pl.e3(new sv0(qx0Var, tLObject, tL_error, (byte) 2));
                break;
        }
    }
}
