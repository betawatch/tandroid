// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rh8 b;

    public /* synthetic */ lg8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                rh8Var.getClass();
                an.h3(new m98((Object) rh8Var, (Object) tL_error, (Object) tLObject, (byte) 2));
                break;
            case 1:
                rh8Var.getClass();
                an.h3(new y18(rh8Var, tL_error, (byte) 25));
                break;
            case 2:
                rh8Var.getClass();
                an.h3(new hg8(rh8Var, (byte) 4));
                break;
            default:
                an.h3(new y18(rh8Var, tLObject, (byte) 24));
                break;
        }
    }
}
