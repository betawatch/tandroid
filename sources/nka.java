// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class nka implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pv0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ nka(pv0 pv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = pv0Var;
        this.c = document;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        pv0 pv0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                pv0Var.a(str, document);
                break;
            default:
                pv0Var.a(str, document);
                break;
        }
    }
}
