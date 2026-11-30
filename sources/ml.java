// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ml implements tl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl b;

    public /* synthetic */ ml(wl wlVar, byte b) {
        this.a = b;
        this.b = wlVar;
    }

    @Override // tl
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        wl wlVar = this.b;
        switch (b) {
            case 0:
                wlVar.e = document;
                wlVar.i(false);
                break;
            default:
                wlVar.e = document;
                wlVar.i(false);
                break;
        }
    }
}
