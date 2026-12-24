// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pld implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qld b;

    public /* synthetic */ pld(qld qldVar, byte b) {
        this.a = b;
        this.b = qldVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        qld qldVar = this.b;
        sld sldVar = (sld) obj;
        switch (b) {
            case 0:
                qldVar.l = null;
                qldVar.i = true;
                TLRPC.TL_webPage tL_webPage = qldVar.j;
                if (tL_webPage != null) {
                    sld.o(tL_webPage);
                }
                qldVar.j = sldVar.c;
                qldVar.c();
                break;
            default:
                qldVar.l = null;
                qldVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = qldVar.j;
                if (tL_webPage2 != null) {
                    sld.o(tL_webPage2);
                }
                qldVar.j = sldVar.c;
                qldVar.c();
                break;
        }
    }
}
