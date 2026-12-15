// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mn6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ dn6(mn6 mn6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = mn6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                mn6 mn6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        bm.f3(new x76(mn6Var, tL_error, (byte) 24));
                        break;
                    }
                } else {
                    bm.f3(new pz5(mn6Var, this.c, tLObject, (byte) 29));
                    break;
                }
                break;
            default:
                bm.f3(new eb5(this.b, tL_error, this.c, tLObject, (byte) 19));
                break;
        }
    }
}
