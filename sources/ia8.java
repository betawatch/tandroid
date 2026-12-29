// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mb8 b;

    public /* synthetic */ ia8(mb8 mb8Var, byte b) {
        this.a = b;
        this.b = mb8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 4;
        mb8 mb8Var = this.b;
        switch (b) {
            case 0:
                mb8Var.getClass();
                nm.h3(new s28(mb8Var, tL_error, tLObject, b2));
                break;
            case 1:
                mb8Var.getClass();
                nm.h3(new lv7(mb8Var, tL_error, (byte) 27));
                break;
            case 2:
                mb8Var.getClass();
                nm.h3(new ea8(mb8Var, b2));
                break;
            default:
                nm.h3(new lv7(mb8Var, tLObject, (byte) 26));
                break;
        }
    }
}
