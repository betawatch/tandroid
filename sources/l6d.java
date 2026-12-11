// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class l6d implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n6d b;

    public /* synthetic */ l6d(n6d n6dVar, byte b) {
        this.a = b;
        this.b = n6dVar;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        n6d n6dVar = this.b;
        p6d p6dVar = (p6d) obj;
        switch (b) {
            case 0:
                n6dVar.l = null;
                n6dVar.i = true;
                TLRPC.TL_webPage tL_webPage = n6dVar.j;
                if (tL_webPage != null) {
                    p6d.o(tL_webPage);
                }
                n6dVar.j = p6dVar.c;
                n6dVar.c();
                break;
            default:
                n6dVar.l = null;
                n6dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = n6dVar.j;
                if (tL_webPage2 != null) {
                    p6d.o(tL_webPage2);
                }
                n6dVar.j = p6dVar.c;
                n6dVar.c();
                break;
        }
    }
}
