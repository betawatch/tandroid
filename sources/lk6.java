// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ lk6(uk6 uk6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = uk6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                uk6 uk6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        ol.d3(new w96(uk6Var, tL_error, (byte) 19));
                        break;
                    }
                } else {
                    ol.d3(new ow5(uk6Var, this.c, tLObject, (byte) 27));
                    break;
                }
                break;
            default:
                ol.d3(new y95(this.b, tL_error, this.c, tLObject, (byte) 18));
                break;
        }
    }
}
