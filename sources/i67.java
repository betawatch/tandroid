// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i67 implements tm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i67(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hm.c3(new mp6(obj, (Object) document, (byte) 18));
                break;
            case 1:
                hm.c3(new i19((s19) obj, document));
                break;
            default:
                hm.c3(new e5b((m6b) obj, document, (byte) 2));
                break;
        }
    }
}
