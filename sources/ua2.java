// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cb2 b;

    public /* synthetic */ ua2(cb2 cb2Var, byte b) {
        this.a = b;
        this.b = cb2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cb2 cb2Var = this.b;
        switch (b) {
            case 0:
                am.f3(new wo1(cb2Var, tL_error, tLObject, (byte) 15));
                break;
            case 1:
                am.f3(new wa2(cb2Var, (byte) 1));
                break;
            default:
                cb2Var.getClass();
                am.f3(new wa2(cb2Var, (byte) 4));
                break;
        }
    }
}
