// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ fm6(gm6 gm6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = gm6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                nm.h3(new cm6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                nm.h3(new cm6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
