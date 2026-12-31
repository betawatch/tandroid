// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv8 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv8 b;

    public /* synthetic */ jv8(kv8 kv8Var, byte b) {
        this.a = b;
        this.b = kv8Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        byte b2 = 1;
        kv8 kv8Var = this.b;
        switch (b) {
            case 0:
                q6e q6eVar = new q6e();
                q6eVar.suggestion = "VALIDATE_PASSWORD";
                q6eVar.peer = new p4c();
                kv8Var.c.getConnectionsManager().sendRequest(q6eVar, new jv8(kv8Var, b2));
                break;
            default:
                kv8Var.c.getMessagesController().c3(true);
                break;
        }
    }
}
