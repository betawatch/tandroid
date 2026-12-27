// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g3f implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i3f b;

    public /* synthetic */ g3f(i3f i3fVar, byte b) {
        this.a = b;
        this.b = i3fVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        i3f i3fVar = this.b;
        k3f k3fVar = (k3f) obj;
        switch (b) {
            case 0:
                i3fVar.l = null;
                i3fVar.i = true;
                TLRPC.TL_webPage tL_webPage = i3fVar.j;
                if (tL_webPage != null) {
                    k3f.o(tL_webPage);
                }
                i3fVar.j = k3fVar.c;
                i3fVar.c();
                break;
            default:
                i3fVar.l = null;
                i3fVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = i3fVar.j;
                if (tL_webPage2 != null) {
                    k3f.o(tL_webPage2);
                }
                i3fVar.j = k3fVar.c;
                i3fVar.c();
                break;
        }
    }
}
