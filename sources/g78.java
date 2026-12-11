// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g78 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m88 b;

    public /* synthetic */ g78(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                m88 m88Var2 = this.b;
                m88Var2.getClass();
                am.f3(new fi7(m88Var2, tL_error, tLObject, false, (byte) 24));
                break;
            case 1:
                m88Var.getClass();
                am.f3(new m38(m88Var, tL_error, (byte) 9));
                break;
            case 2:
                m88Var.getClass();
                am.f3(new c78(m88Var, (byte) 5));
                break;
            default:
                am.f3(new m38(m88Var, tLObject, (byte) 8));
                break;
        }
    }
}
