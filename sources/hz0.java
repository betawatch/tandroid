// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz0 b;

    public /* synthetic */ hz0(iz0 iz0Var, byte b) {
        this.a = b;
        this.b = iz0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        iz0 iz0Var = this.b;
        switch (b) {
            case 0:
                nz0 nz0Var = iz0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    wp7.w1(nz0Var.L).f4((TLRPC.TL_updates) tLObject, false);
                }
                an.h3(new my0(nz0Var, (byte) 16));
                break;
            default:
                an.h3(new fy0(iz0Var, tLObject, tL_error, (byte) 1));
                break;
        }
    }
}
