// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm implements zm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn b;

    public /* synthetic */ sm(cn cnVar, byte b) {
        this.a = b;
        this.b = cnVar;
    }

    @Override // zm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        cn cnVar = this.b;
        switch (b) {
            case 0:
                cnVar.e = document;
                cnVar.i(false);
                break;
            default:
                cnVar.e = document;
                cnVar.i(false);
                break;
        }
    }
}
