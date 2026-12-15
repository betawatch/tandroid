// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ in6(rn6 rn6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = rn6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                rn6 rn6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        bm.f3(new d86(rn6Var, tL_error, (byte) 24));
                        break;
                    }
                } else {
                    bm.f3(new uz5(rn6Var, this.c, tLObject, (byte) 29));
                    break;
                }
                break;
            default:
                bm.f3(new kb5(this.b, tL_error, this.c, tLObject, (byte) 19));
                break;
        }
    }
}
