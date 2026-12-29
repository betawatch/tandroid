// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu7 b;

    public /* synthetic */ bu7(xu7 xu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new fk7(xu7Var, tLObject, (byte) 24));
                break;
            default:
                if (!(tLObject instanceof y1d)) {
                    xu7Var.getClass();
                    break;
                } else {
                    xu7Var.getMessagesController().d4((y1d) tLObject, false);
                    break;
                }
        }
    }
}
