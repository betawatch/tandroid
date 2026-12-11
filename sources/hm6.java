// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ hm6(qm6 qm6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = qm6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                qm6 qm6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        am.f3(new b76(qm6Var, tL_error, (byte) 25));
                        break;
                    }
                } else {
                    am.f3(new ty5(qm6Var, this.c, tLObject, (byte) 29));
                    break;
                }
                break;
            default:
                am.f3(new tb5(this.b, tL_error, this.c, tLObject, (byte) 18));
                break;
        }
    }
}
