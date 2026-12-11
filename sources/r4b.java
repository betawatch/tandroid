// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r4b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o5b b;

    public /* synthetic */ r4b(o5b o5bVar, byte b) {
        this.a = b;
        this.b = o5bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o5b o5bVar = this.b;
        switch (b) {
            case 0:
                am.f3(new u3b(o5bVar, tLObject, (byte) 1));
                break;
            case 1:
                am.f3(new u3b(o5bVar, tLObject, (byte) 2));
                break;
            case 2:
                am.f3(new u3b(o5bVar, tLObject, (byte) 3));
                break;
            case 3:
                am.f3(new u3b(o5bVar, tLObject, (byte) 4));
                break;
            default:
                am.f3(new u3b(o5bVar, tLObject, (byte) 0));
                break;
        }
    }
}
