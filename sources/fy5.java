// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hy5 b;

    public /* synthetic */ fy5(hy5 hy5Var, byte b) {
        this.a = b;
        this.b = hy5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hy5 hy5Var = this.b;
        switch (b) {
            case 0:
                am.f3(new qi4(hy5Var, tL_error, tLObject, (byte) 28));
                break;
            default:
                am.f3(new ti5(hy5Var, tL_error, (byte) 16));
                break;
        }
    }
}
