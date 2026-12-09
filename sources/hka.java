// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class hka implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ hka(hv0 hv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = hv0Var;
        this.c = document;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        hv0 hv0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                hv0Var.a(str, document);
                break;
            default:
                hv0Var.a(str, document);
                break;
        }
    }
}
