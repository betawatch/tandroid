// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na7 implements zm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ na7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nm.h3(new d77((xa7) obj, document, (byte) 1));
                break;
            case 1:
                nm.h3(new h79((s79) obj, document));
                break;
            default:
                nm.h3(new r0b(obj, (Object) document, (byte) 17));
                break;
        }
    }
}
