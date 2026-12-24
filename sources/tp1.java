// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ TLRPC.User d;

    public /* synthetic */ tp1(zv1 zv1Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = tL_attachMenuBot;
        this.d = user;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLRPC.User user = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new vp1(zv1Var, tL_error, tL_attachMenuBot, user));
                break;
            default:
                bm.g3(new vp1(zv1Var, tL_attachMenuBot, tL_error, user));
                break;
        }
    }
}
