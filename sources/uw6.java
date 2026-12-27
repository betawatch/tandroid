// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx6 b;

    public /* synthetic */ uw6(jx6 jx6Var, byte b) {
        this.a = b;
        this.b = jx6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jx6 jx6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new dt6((Object) jx6Var, (Object) tL_error, (byte) 10));
                break;
            default:
                an.h3(new tw6(jx6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
