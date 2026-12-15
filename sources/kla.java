// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class kla implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ kla(hv0 hv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = hv0Var;
        this.c = document;
    }

    @Override // qmc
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
