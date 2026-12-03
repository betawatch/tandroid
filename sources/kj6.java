// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ kj6(lj6 lj6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = lj6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                pl.e3(new hj6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                pl.e3(new hj6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
