// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gy6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ zg0 d;

    public /* synthetic */ gy6(zg0 zg0Var, boolean z, long j, byte b) {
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
                bm.f3(new v71(zg0Var, (Object) tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                bm.f3(new v71(zg0Var, (Object) tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}
