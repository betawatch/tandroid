// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ TLRPC.User d;

    public /* synthetic */ mr1(wx1 wx1Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = tL_attachMenuBot;
        this.d = user;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLRPC.User user = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new qr1(wx1Var, tL_error, tL_attachMenuBot, user));
                break;
            default:
                cn.g3(new qr1(wx1Var, tL_attachMenuBot, tL_error, user));
                break;
        }
    }
}
