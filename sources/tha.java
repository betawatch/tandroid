// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class tha implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ tha(wu0 wu0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = wu0Var;
        this.c = document;
    }

    @Override // pic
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
