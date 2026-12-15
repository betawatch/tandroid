// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t8d implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u8d b;

    public /* synthetic */ t8d(u8d u8dVar, byte b) {
        this.a = b;
        this.b = u8dVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        u8d u8dVar = this.b;
        w8d w8dVar = (w8d) obj;
        switch (b) {
            case 0:
                u8dVar.l = null;
                u8dVar.i = true;
                TLRPC.TL_webPage tL_webPage = u8dVar.j;
                if (tL_webPage != null) {
                    w8d.o(tL_webPage);
                }
                u8dVar.j = w8dVar.c;
                u8dVar.c();
                break;
            default:
                u8dVar.l = null;
                u8dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = u8dVar.j;
                if (tL_webPage2 != null) {
                    w8d.o(tL_webPage2);
                }
                u8dVar.j = w8dVar.c;
                u8dVar.c();
                break;
        }
    }
}
