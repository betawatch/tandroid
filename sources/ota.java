// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ota implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ ota(vv0 vv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = vv0Var;
        this.c = document;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        vv0 vv0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                vv0Var.a(str, document);
                break;
            default:
                vv0Var.a(str, document);
                break;
        }
    }
}
