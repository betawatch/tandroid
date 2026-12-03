// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class uha implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ uha(wu0 wu0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = wu0Var;
        this.c = document;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        wu0 wu0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                wu0Var.a(str, document);
                break;
            default:
                wu0Var.a(str, document);
                break;
        }
    }
}
