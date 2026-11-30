// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d2d implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e2d b;

    public /* synthetic */ d2d(e2d e2dVar, byte b) {
        this.a = b;
        this.b = e2dVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        e2d e2dVar = this.b;
        g2d g2dVar = (g2d) obj;
        switch (b) {
            case 0:
                e2dVar.l = null;
                e2dVar.i = true;
                TLRPC.TL_webPage tL_webPage = e2dVar.j;
                if (tL_webPage != null) {
                    g2d.o(tL_webPage);
                }
                e2dVar.j = g2dVar.c;
                e2dVar.c();
                break;
            default:
                e2dVar.l = null;
                e2dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = e2dVar.j;
                if (tL_webPage2 != null) {
                    g2d.o(tL_webPage2);
                }
                e2dVar.j = g2dVar.c;
                e2dVar.c();
                break;
        }
    }
}
