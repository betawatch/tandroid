// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l0d implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0d b;

    public /* synthetic */ l0d(m0d m0dVar, byte b) {
        this.a = b;
        this.b = m0dVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        m0d m0dVar = this.b;
        o0d o0dVar = (o0d) obj;
        switch (b) {
            case 0:
                m0dVar.l = null;
                m0dVar.i = true;
                TLRPC.TL_webPage tL_webPage = m0dVar.j;
                if (tL_webPage != null) {
                    o0d.o(tL_webPage);
                }
                m0dVar.j = o0dVar.c;
                m0dVar.c();
                break;
            default:
                m0dVar.l = null;
                m0dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = m0dVar.j;
                if (tL_webPage2 != null) {
                    o0d.o(tL_webPage2);
                }
                m0dVar.j = o0dVar.c;
                m0dVar.c();
                break;
        }
    }
}
