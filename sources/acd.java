// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class acd implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bcd b;

    public /* synthetic */ acd(bcd bcdVar, byte b) {
        this.a = b;
        this.b = bcdVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        bcd bcdVar = this.b;
        dcd dcdVar = (dcd) obj;
        switch (b) {
            case 0:
                bcdVar.l = null;
                bcdVar.i = true;
                TLRPC.TL_webPage tL_webPage = bcdVar.j;
                if (tL_webPage != null) {
                    dcd.o(tL_webPage);
                }
                bcdVar.j = dcdVar.c;
                bcdVar.c();
                break;
            default:
                bcdVar.l = null;
                bcdVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = bcdVar.j;
                if (tL_webPage2 != null) {
                    dcd.o(tL_webPage2);
                }
                bcdVar.j = dcdVar.c;
                bcdVar.c();
                break;
        }
    }
}
