// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp6 b;

    public /* synthetic */ kp6(zp6 zp6Var, byte b) {
        this.a = b;
        this.b = zp6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zp6 zp6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new jn6((Object) zp6Var, (Object) tL_error, (byte) 2));
                break;
            default:
                am.f3(new jp6(zp6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
