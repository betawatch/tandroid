// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h3d implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i3d b;

    public /* synthetic */ h3d(i3d i3dVar, byte b) {
        this.a = b;
        this.b = i3dVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        i3d i3dVar = this.b;
        k3d k3dVar = (k3d) obj;
        switch (b) {
            case 0:
                i3dVar.l = null;
                i3dVar.i = true;
                TLRPC.TL_webPage tL_webPage = i3dVar.j;
                if (tL_webPage != null) {
                    k3d.o(tL_webPage);
                }
                i3dVar.j = k3dVar.c;
                i3dVar.c();
                break;
            default:
                i3dVar.l = null;
                i3dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = i3dVar.j;
                if (tL_webPage2 != null) {
                    k3d.o(tL_webPage2);
                }
                i3dVar.j = k3dVar.c;
                i3dVar.c();
                break;
        }
    }
}
