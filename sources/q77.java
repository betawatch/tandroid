// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q77 implements sl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q77(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sl
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gl.d3(new tq6(obj, (Object) document, (byte) 17));
                break;
            case 1:
                gl.d3(new k39((u39) obj, document));
                break;
            default:
                gl.d3(new y1b((q8b) obj, document, (byte) 5));
                break;
        }
    }
}
