// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ rl6(bm6 bm6Var, String str, byte b) {
        this.a = b;
        this.b = bm6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        bm6 bm6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new tl6(bm6Var, tL_error, str, tLObject));
                break;
            default:
                nm.h3(new tl6(bm6Var, tL_error, tLObject, str));
                break;
        }
    }
}
