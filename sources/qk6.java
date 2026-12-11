// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ qk6(zk6 zk6Var, String str, byte b) {
        this.a = b;
        this.b = zk6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new sk6(zk6Var, tL_error, str, tLObject));
                break;
            default:
                am.f3(new sk6(zk6Var, tL_error, tLObject, str));
                break;
        }
    }
}
