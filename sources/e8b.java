// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e8b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a9b b;

    public /* synthetic */ e8b(a9b a9bVar, byte b) {
        this.a = b;
        this.b = a9bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        a9b a9bVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new g7b(a9bVar, tLObject, (byte) 1));
                break;
            case 1:
                bm.g3(new g7b(a9bVar, tLObject, (byte) 2));
                break;
            case 2:
                bm.g3(new g7b(a9bVar, tLObject, (byte) 3));
                break;
            case 3:
                bm.g3(new g7b(a9bVar, tLObject, (byte) 4));
                break;
            default:
                bm.g3(new g7b(a9bVar, tLObject, (byte) 0));
                break;
        }
    }
}
