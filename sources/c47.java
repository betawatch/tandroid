// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c47 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ kh0 d;

    public /* synthetic */ c47(kh0 kh0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = kh0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kh0 kh0Var = this.d;
        switch (b) {
            case 0:
                cm.f3(new m81(kh0Var, (Object) tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                cm.f3(new m81(kh0Var, (Object) tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}
