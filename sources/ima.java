// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ima implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pv0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ ima(pv0 pv0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = pv0Var;
        this.c = document;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        pv0 pv0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                pv0Var.a(str, document);
                break;
            default:
                pv0Var.a(str, document);
                break;
        }
    }
}
