// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do6 b;

    public /* synthetic */ on6(do6 do6Var, byte b) {
        this.a = b;
        this.b = do6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        do6 do6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new y96(do6Var, tL_error, (byte) 26));
                break;
            default:
                pl.e3(new nn6(do6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
