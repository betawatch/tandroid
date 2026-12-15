// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h8d implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j8d b;

    public /* synthetic */ h8d(j8d j8dVar, byte b) {
        this.a = b;
        this.b = j8dVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        j8d j8dVar = this.b;
        l8d l8dVar = (l8d) obj;
        switch (b) {
            case 0:
                j8dVar.l = null;
                j8dVar.i = true;
                TLRPC.TL_webPage tL_webPage = j8dVar.j;
                if (tL_webPage != null) {
                    l8d.o(tL_webPage);
                }
                j8dVar.j = l8dVar.c;
                j8dVar.c();
                break;
            default:
                j8dVar.l = null;
                j8dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = j8dVar.j;
                if (tL_webPage2 != null) {
                    l8d.o(tL_webPage2);
                }
                j8dVar.j = l8dVar.c;
                j8dVar.c();
                break;
        }
    }
}
