// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class q47 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ii0 d;

    public /* synthetic */ q47(ii0 ii0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ii0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ii0 ii0Var = this.d;
        switch (b) {
            case 0:
                an.h3(new f91(ii0Var, (Object) tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                an.h3(new f91(ii0Var, (Object) tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}
