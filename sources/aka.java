// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class aka implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ aka(hv0 hv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = hv0Var;
        this.c = document;
    }

    @Override // xkc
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
