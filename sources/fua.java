// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class fua implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ fua(tw0 tw0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = tw0Var;
        this.c = document;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        tw0 tw0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                tw0Var.a(str, document);
                break;
            default:
                tw0Var.a(str, document);
                break;
        }
    }
}
