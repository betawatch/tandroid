// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll implements sl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vl b;

    public /* synthetic */ ll(vl vlVar, byte b) {
        this.a = b;
        this.b = vlVar;
    }

    @Override // sl
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        vl vlVar = this.b;
        switch (b) {
            case 0:
                vlVar.e = document;
                vlVar.i(false);
                break;
            default:
                vlVar.e = document;
                vlVar.i(false);
                break;
        }
    }
}
