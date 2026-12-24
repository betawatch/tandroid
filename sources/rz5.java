// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz5 b;

    public /* synthetic */ rz5(uz5 uz5Var, byte b) {
        this.a = b;
        this.b = uz5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        uz5 uz5Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new sz5(uz5Var, tL_error, tLObject, (byte) 0));
                break;
            default:
                bm.g3(new ek5(uz5Var, tL_error, (byte) 16));
                break;
        }
    }
}
