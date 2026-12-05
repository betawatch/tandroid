// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u87 implements bm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pl.e3(new kq6(obj, (Object) document, (byte) 19));
                break;
            case 1:
                pl.e3(new m59((w59) obj, document));
                break;
            default:
                pl.e3(new pza(obj, (Object) document, (byte) 17));
                break;
        }
    }
}
