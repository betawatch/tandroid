// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy0 b;

    public /* synthetic */ hy0(iy0 iy0Var, byte b) {
        this.a = b;
        this.b = iy0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        iy0 iy0Var = this.b;
        switch (b) {
            case 0:
                ny0 ny0Var = iy0Var.d;
                if (tLObject instanceof d2d) {
                    mk7.w1(ny0Var.L).d4((d2d) tLObject, false);
                }
                nm.h3(new mx0(ny0Var, (byte) 16));
                break;
            default:
                nm.h3(new kw0(iy0Var, tLObject, tL_error, (byte) 2));
                break;
        }
    }
}
