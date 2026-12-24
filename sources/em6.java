// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ em6(nm6 nm6Var, String str, byte b) {
        this.a = b;
        this.b = nm6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        nm6 nm6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new gm6(nm6Var, tL_error, str, tLObject));
                break;
            default:
                bm.g3(new gm6(nm6Var, tL_error, tLObject, str));
                break;
        }
    }
}
