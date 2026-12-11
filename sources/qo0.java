// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xkc b;
    public final /* synthetic */ xkc c;

    public /* synthetic */ qo0(xkc xkcVar, xkc xkcVar2, byte b) {
        this.a = b;
        this.b = xkcVar;
        this.c = xkcVar2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                am.f3(new kx6(tL_error, this.b, this.c));
                break;
            default:
                am.f3(new bf7(tL_error, this.b, tLObject, this.c, (byte) 9));
                break;
        }
    }
}
