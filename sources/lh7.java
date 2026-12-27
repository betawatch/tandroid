// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh7 implements mn {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lh7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mn
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                an.h3(new xd7((vh7) obj, document, (byte) 2));
                break;
            case 1:
                an.h3(new hg9((sg9) obj, document));
                break;
            default:
                an.h3(new jbb(obj, (Object) document, (byte) 20));
                break;
        }
    }
}
