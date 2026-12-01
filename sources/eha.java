// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class eha implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ eha(ku0 ku0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = ku0Var;
        this.c = document;
    }

    @Override // shc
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
