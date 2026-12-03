// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class j87 implements am {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // am
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ol.d3(new mr6(obj, (Object) document, (byte) 17));
                break;
            case 1:
                ol.d3(new c49((m49) obj, document));
                break;
            default:
                ol.d3(new p2b(obj, (Object) document, (byte) 6));
                break;
        }
    }
}
