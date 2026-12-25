// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ cs6(ns6 ns6Var, String str, byte b) {
        this.a = b;
        this.b = ns6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        ns6 ns6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new es6(ns6Var, tL_error, str, tLObject));
                break;
            default:
                cn.g3(new es6(ns6Var, tL_error, tLObject, str));
                break;
        }
    }
}
