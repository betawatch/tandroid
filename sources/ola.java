// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ola implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ ola(hv0 hv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = hv0Var;
        this.c = document;
    }

    @Override // zmc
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
