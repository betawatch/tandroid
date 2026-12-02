// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
