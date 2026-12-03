// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i87 implements am {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // am
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ol.d3(new lr6(obj, (Object) document, (byte) 17));
                break;
            case 1:
                ol.d3(new b49((l49) obj, document));
                break;
            default:
                ol.d3(new o2b(obj, (Object) document, (byte) 6));
                break;
        }
    }
}
