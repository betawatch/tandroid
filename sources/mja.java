// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class mja implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ mja(cv0 cv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = cv0Var;
        this.c = document;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        cv0 cv0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                cv0Var.a(str, document);
                break;
            default:
                cv0Var.a(str, document);
                break;
        }
    }
}
