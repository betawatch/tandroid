// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class bja implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ bja(xu0 xu0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = xu0Var;
        this.c = document;
    }

    @Override // fkc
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
