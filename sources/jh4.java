// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi4 b;

    public /* synthetic */ jh4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new d24(hi4Var, tLObject, (byte) 27));
                break;
            default:
                hi4Var.getClass();
                pl.e3(new ex2(hi4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
