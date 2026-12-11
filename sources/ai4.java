// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi4 b;

    public /* synthetic */ ai4(yi4 yi4Var, byte b) {
        this.a = b;
        this.b = yi4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        yi4 yi4Var = this.b;
        switch (b) {
            case 0:
                am.f3(new ci4(yi4Var, tLObject, (byte) 0));
                break;
            default:
                yi4Var.getClass();
                am.f3(new d13(yi4Var, tL_error, tLObject, (byte) 28));
                break;
        }
    }
}
