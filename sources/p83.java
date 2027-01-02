// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p83 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r83 b;

    public /* synthetic */ p83(r83 r83Var, byte b) {
        this.a = b;
        this.b = r83Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        byte b2 = 1;
        r83 r83Var = this.b;
        switch (b) {
            case 0:
                v6e v6eVar = new v6e();
                v6eVar.suggestion = "VALIDATE_PASSWORD";
                v6eVar.peer = new z2c();
                r83Var.getConnectionsManager().sendRequest(v6eVar, new p83(r83Var, b2));
                break;
            default:
                r83Var.getMessagesController().c3(true);
                break;
        }
    }
}
