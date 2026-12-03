// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f4d implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g4d b;

    public /* synthetic */ f4d(g4d g4dVar, byte b) {
        this.a = b;
        this.b = g4dVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        g4d g4dVar = this.b;
        i4d i4dVar = (i4d) obj;
        switch (b) {
            case 0:
                g4dVar.l = null;
                g4dVar.i = true;
                TLRPC.TL_webPage tL_webPage = g4dVar.j;
                if (tL_webPage != null) {
                    i4d.o(tL_webPage);
                }
                g4dVar.j = i4dVar.c;
                g4dVar.c();
                break;
            default:
                g4dVar.l = null;
                g4dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = g4dVar.j;
                if (tL_webPage2 != null) {
                    i4d.o(tL_webPage2);
                }
                g4dVar.j = i4dVar.c;
                g4dVar.c();
                break;
        }
    }
}
