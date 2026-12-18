// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jg7 implements om {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jg7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // om
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cm.f3(new kg7((ug7) obj, document, (byte) 0));
                break;
            case 1:
                cm.f3(new te9((df9) obj, document));
                break;
            default:
                cm.f3(new gab(obj, (Object) document, (byte) 13));
                break;
        }
    }
}
