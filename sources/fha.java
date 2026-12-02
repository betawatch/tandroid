// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
