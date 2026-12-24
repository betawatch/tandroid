// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class fva implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uw0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ fva(uw0 uw0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = uw0Var;
        this.c = document;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        uw0 uw0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                uw0Var.a(str, document);
                break;
            default:
                uw0Var.a(str, document);
                break;
        }
    }
}
