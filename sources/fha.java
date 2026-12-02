// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class fha implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ fha(ku0 ku0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = ku0Var;
        this.c = document;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        ku0 ku0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                ku0Var.a(str, document);
                break;
            default:
                ku0Var.a(str, document);
                break;
        }
    }
}
