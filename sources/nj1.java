// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj1 b;

    public /* synthetic */ nj1(vj1 vj1Var, byte b) {
        this.a = b;
        this.b = vj1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vj1 vj1Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new a21(vj1Var, tLObject, (byte) 29));
                break;
            case 1:
                if (mob.d(psb.b, tLObject)) {
                    nm.h3(new mj1(vj1Var, (byte) 5));
                    break;
                }
                break;
            case 2:
                nm.h3(new a21(vj1Var, tL_error, (byte) 28));
                break;
            default:
                nm.h3(new kw0(vj1Var, tL_error, tLObject, (byte) 20));
                break;
        }
    }
}
