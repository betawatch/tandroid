// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh7 implements on {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gh7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // on
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cn.g3(new td7((qh7) obj, document, (byte) 1));
                break;
            case 1:
                cn.g3(new mf9((xf9) obj, document));
                break;
            default:
                cn.g3(new xab(obj, (Object) document, (byte) 18));
                break;
        }
    }
}
