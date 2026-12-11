// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ el6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ dl6(el6 el6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = el6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                am.f3(new al6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                am.f3(new al6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
