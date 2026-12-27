// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn4 b;

    public /* synthetic */ cn4(zn4 zn4Var, byte b) {
        this.a = b;
        this.b = zn4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zn4 zn4Var = this.b;
        switch (b) {
            case 0:
                an.h3(new en4(zn4Var, tLObject, (byte) 2));
                break;
            default:
                zn4Var.getClass();
                an.h3(new p33(zn4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
