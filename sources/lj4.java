// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik4 b;

    public /* synthetic */ lj4(ik4 ik4Var, byte b) {
        this.a = b;
        this.b = ik4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ik4 ik4Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new nj4(ik4Var, tLObject, (byte) 2));
                break;
            default:
                ik4Var.getClass();
                nm.h3(new oj4(ik4Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
