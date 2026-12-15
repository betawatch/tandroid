// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta7 implements nm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ta7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new qo6(obj, (Object) document, (byte) 21));
                break;
            case 1:
                bm.f3(new z79((j89) obj, document));
                break;
            default:
                bm.f3(new dra(obj, (Object) document, (byte) 28));
                break;
        }
    }
}
