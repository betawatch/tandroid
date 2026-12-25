// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class gkd implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hkd b;

    public /* synthetic */ gkd(hkd hkdVar, byte b) {
        this.a = b;
        this.b = hkdVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        hkd hkdVar = this.b;
        jkd jkdVar = (jkd) obj;
        switch (b) {
            case 0:
                hkdVar.l = null;
                hkdVar.i = true;
                TLRPC.TL_webPage tL_webPage = hkdVar.j;
                if (tL_webPage != null) {
                    jkd.o(tL_webPage);
                }
                hkdVar.j = jkdVar.c;
                hkdVar.c();
                break;
            default:
                hkdVar.l = null;
                hkdVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = hkdVar.j;
                if (tL_webPage2 != null) {
                    jkd.o(tL_webPage2);
                }
                hkdVar.j = jkdVar.c;
                hkdVar.c();
                break;
        }
    }
}
