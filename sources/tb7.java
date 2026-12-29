// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb7 implements zm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tb7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nm.h3(new y57((dc7) obj, document, (byte) 4));
                break;
            case 1:
                nm.h3(new b99((m99) obj, document));
                break;
            default:
                nm.h3(new o1b(obj, (Object) document, (byte) 22));
                break;
        }
    }
}
