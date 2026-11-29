// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class afa implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yu0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ afa(yu0 yu0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = yu0Var;
        this.c = document;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        yu0 yu0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                yu0Var.a(str, document);
                break;
            default:
                yu0Var.a(str, document);
                break;
        }
    }
}
