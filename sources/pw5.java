// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pw5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw5 b;

    public /* synthetic */ pw5(sw5 sw5Var, byte b) {
        this.a = b;
        this.b = sw5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sw5 sw5Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new qw5(sw5Var, tL_error, tLObject, (byte) 0));
                break;
            default:
                pl.e3(new pk5(sw5Var, tL_error, (byte) 11));
                break;
        }
    }
}
