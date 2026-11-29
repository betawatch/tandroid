// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e28 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;

    public /* synthetic */ e28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.getClass();
                hm.c3(new kf7((Object) j38Var, (Object) tL_error, (Object) tLObject, (byte) 17));
                break;
            case 1:
                j38Var.getClass();
                hm.c3(new vn7(j38Var, tL_error, (byte) 23));
                break;
            case 2:
                j38Var.getClass();
                hm.c3(new a28(j38Var, (byte) 5));
                break;
            default:
                hm.c3(new vn7(j38Var, tLObject, (byte) 22));
                break;
        }
    }
}
