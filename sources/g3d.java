// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g3d implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3d b;

    public /* synthetic */ g3d(h3d h3dVar, byte b) {
        this.a = b;
        this.b = h3dVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        h3d h3dVar = this.b;
        j3d j3dVar = (j3d) obj;
        switch (b) {
            case 0:
                h3dVar.l = null;
                h3dVar.i = true;
                TLRPC.TL_webPage tL_webPage = h3dVar.j;
                if (tL_webPage != null) {
                    j3d.o(tL_webPage);
                }
                h3dVar.j = j3dVar.c;
                h3dVar.c();
                break;
            default:
                h3dVar.l = null;
                h3dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = h3dVar.j;
                if (tL_webPage2 != null) {
                    j3d.o(tL_webPage2);
                }
                h3dVar.j = j3dVar.c;
                h3dVar.c();
                break;
        }
    }
}
