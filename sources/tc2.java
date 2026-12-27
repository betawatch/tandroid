// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd2 b;

    public /* synthetic */ tc2(cd2 cd2Var, byte b) {
        this.a = b;
        this.b = cd2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cd2 cd2Var = this.b;
        switch (b) {
            case 0:
                an.h3(new dr1(cd2Var, tL_error, tLObject, (byte) 14));
                break;
            case 1:
                an.h3(new vc2(cd2Var, (byte) 2));
                break;
            default:
                cd2Var.getClass();
                an.h3(new vc2(cd2Var, (byte) 3));
                break;
        }
    }
}
