// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class e57 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ii0 d;

    public /* synthetic */ e57(ii0 ii0Var, boolean z, long j, byte b) {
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
                an.h3(new g91(ii0Var, (Object) tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                an.h3(new g91(ii0Var, (Object) tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}
