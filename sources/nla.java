// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class nla implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ nla(hv0 hv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = hv0Var;
        this.c = document;
    }

    @Override // xmc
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
