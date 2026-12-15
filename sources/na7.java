// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na7 implements nm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ na7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new lo6(obj, (Object) document, (byte) 21));
                break;
            case 1:
                bm.f3(new t79((d89) obj, document));
                break;
            default:
                bm.f3(new hra(obj, (Object) document, (byte) 27));
                break;
        }
    }
}
