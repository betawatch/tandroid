// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class uha implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ uha(xu0 xu0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = xu0Var;
        this.c = document;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        xu0 xu0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                xu0Var.a(str, document);
                break;
            default:
                xu0Var.a(str, document);
                break;
        }
    }
}
