// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
