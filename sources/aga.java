// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class aga implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt0 b;
    public final /* synthetic */ TLRPC.Document c;

    public /* synthetic */ aga(yt0 yt0Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = yt0Var;
        this.c = document;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.Document document = this.c;
        yt0 yt0Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                yt0Var.a(str, document);
                break;
            default:
                yt0Var.a(str, document);
                break;
        }
    }
}
