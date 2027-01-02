// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gs8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs8 b;

    public /* synthetic */ gs8(hs8 hs8Var, byte b) {
        this.a = b;
        this.b = hs8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        byte b2 = 1;
        hs8 hs8Var = this.b;
        switch (b) {
            case 0:
                v6e v6eVar = new v6e();
                v6eVar.suggestion = "VALIDATE_PASSWORD";
                v6eVar.peer = new z2c();
                hs8Var.c.getConnectionsManager().sendRequest(v6eVar, new gs8(hs8Var, b2));
                break;
            default:
                hs8Var.c.getMessagesController().c3(true);
                break;
        }
    }
}
