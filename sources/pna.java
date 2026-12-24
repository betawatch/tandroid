// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class pna implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dv0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ pna(dv0 dv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = dv0Var;
        this.c = document;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        dv0 dv0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                dv0Var.a(str, document);
                break;
            default:
                dv0Var.a(str, document);
                break;
        }
    }
}
