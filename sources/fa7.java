// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa7 implements nm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fa7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new qn6(obj, (Object) document, (byte) 22));
                break;
            case 1:
                bm.f3(new c79((m79) obj, document));
                break;
            default:
                bm.f3(new fqa(obj, (Object) document, (byte) 27));
                break;
        }
    }
}
