// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ rj6(ak6 ak6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = ak6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ak6 ak6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        gl.d3(new c96(ak6Var, tL_error, (byte) 19));
                        break;
                    }
                } else {
                    gl.d3(new uv5(ak6Var, this.c, tLObject, (byte) 27));
                    break;
                }
                break;
            default:
                gl.d3(new e95(this.b, tL_error, this.c, tLObject, (byte) 18));
                break;
        }
    }
}
