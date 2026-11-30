// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q67 implements tl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q67(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tl
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hl.d3(new vp6(obj, (Object) document, (byte) 18));
                break;
            case 1:
                hl.d3(new h29((r29) obj, document));
                break;
            default:
                hl.d3(new u0b((l7b) obj, document, (byte) 5));
                break;
        }
    }
}
