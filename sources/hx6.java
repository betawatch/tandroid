// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class hx6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ zg0 d;

    public /* synthetic */ hx6(zg0 zg0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = zg0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zg0 zg0Var = this.d;
        switch (b) {
            case 0:
                am.f3(new s71(zg0Var, (Object) tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                am.f3(new s71(zg0Var, (Object) tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}
