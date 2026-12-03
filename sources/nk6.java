// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nk6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ nk6(wk6 wk6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = wk6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                wk6 wk6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        pl.e3(new y96(wk6Var, tL_error, (byte) 19));
                        break;
                    }
                } else {
                    pl.e3(new qw5(wk6Var, this.c, tLObject, (byte) 27));
                    break;
                }
                break;
            default:
                pl.e3(new aa5(this.b, tL_error, this.c, tLObject, (byte) 18));
                break;
        }
    }
}
