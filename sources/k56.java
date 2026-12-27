// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k56 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m56 b;

    public /* synthetic */ k56(m56 m56Var, byte b) {
        this.a = b;
        this.b = m56Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        m56 m56Var = this.b;
        switch (b) {
            case 0:
                an.h3(new c56(m56Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                an.h3(new xe5(m56Var, tL_error, (byte) 24));
                break;
        }
    }
}
