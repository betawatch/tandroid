// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bb2 b;

    public /* synthetic */ sa2(bb2 bb2Var, byte b) {
        this.a = b;
        this.b = bb2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        bb2 bb2Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new ip1(bb2Var, tL_error, tLObject, (byte) 15));
                break;
            case 1:
                nm.h3(new ua2(bb2Var, (byte) 2));
                break;
            default:
                bb2Var.getClass();
                nm.h3(new ua2(bb2Var, (byte) 3));
                break;
        }
    }
}
