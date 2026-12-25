// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class p56 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r56 b;

    public /* synthetic */ p56(r56 r56Var, byte b) {
        this.a = b;
        this.b = r56Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        r56 r56Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new h56(r56Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                cn.g3(new af5(r56Var, tL_error, (byte) 24));
                break;
        }
    }
}
