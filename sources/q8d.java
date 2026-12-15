// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q8d implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8d b;

    public /* synthetic */ q8d(s8d s8dVar, byte b) {
        this.a = b;
        this.b = s8dVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        s8d s8dVar = this.b;
        u8d u8dVar = (u8d) obj;
        switch (b) {
            case 0:
                s8dVar.l = null;
                s8dVar.i = true;
                TLRPC.TL_webPage tL_webPage = s8dVar.j;
                if (tL_webPage != null) {
                    u8d.o(tL_webPage);
                }
                s8dVar.j = u8dVar.c;
                s8dVar.c();
                break;
            default:
                s8dVar.l = null;
                s8dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = s8dVar.j;
                if (tL_webPage2 != null) {
                    u8d.o(tL_webPage2);
                }
                s8dVar.j = u8dVar.c;
                s8dVar.c();
                break;
        }
    }
}
