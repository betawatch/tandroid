// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj4 b;

    public /* synthetic */ ni4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new z24(kj4Var, tLObject, (byte) 28));
                break;
            default:
                kj4Var.getClass();
                bm.g3(new n13(kj4Var, tL_error, tLObject, (byte) 29));
                break;
        }
    }
}
