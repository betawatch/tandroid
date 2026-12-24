// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class hz6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ zg0 d;

    public /* synthetic */ hz6(zg0 zg0Var, boolean z, long j, byte b) {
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
                bm.g3(new s71((uz6) zg0Var, tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                bm.g3(new s71((pk7) zg0Var, tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}
