// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bjd implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ djd b;

    public /* synthetic */ bjd(djd djdVar, byte b) {
        this.a = b;
        this.b = djdVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        djd djdVar = this.b;
        fjd fjdVar = (fjd) obj;
        switch (b) {
            case 0:
                djdVar.l = null;
                djdVar.i = true;
                TLRPC.TL_webPage tL_webPage = djdVar.j;
                if (tL_webPage != null) {
                    fjd.o(tL_webPage);
                }
                djdVar.j = fjdVar.c;
                djdVar.c();
                break;
            default:
                djdVar.l = null;
                djdVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = djdVar.j;
                if (tL_webPage2 != null) {
                    fjd.o(tL_webPage2);
                }
                djdVar.j = fjdVar.c;
                djdVar.c();
                break;
        }
    }
}
