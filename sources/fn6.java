// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ fn6(on6 on6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = on6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                on6 on6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        bm.f3(new z76(on6Var, tL_error, (byte) 24));
                        break;
                    }
                } else {
                    bm.f3(new rz5(on6Var, this.c, tLObject, (byte) 29));
                    break;
                }
                break;
            default:
                bm.f3(new gb5(this.b, tL_error, this.c, tLObject, (byte) 19));
                break;
        }
    }
}
