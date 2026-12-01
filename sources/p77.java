// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p77 implements sl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p77(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sl
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gl.d3(new sq6(obj, (Object) document, (byte) 17));
                break;
            case 1:
                gl.d3(new l39((v39) obj, document));
                break;
            default:
                gl.d3(new w1b(obj, (Object) document, (byte) 6));
                break;
        }
    }
}
